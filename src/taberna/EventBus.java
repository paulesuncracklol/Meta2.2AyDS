package taberna;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * EventBus simple que permite suscribir, desuscribir y publicar eventos.
 * Soporta suscribirse a clases base (por ejemplo Event.class para recibir todo)
 * porque al publicar se notifica a todos los suscriptores cuyo tipo es
 * assignable desde la clase del evento.
 */
public class EventBus {
    private final Map<Class<?>, CopyOnWriteArrayList<EventListener<?>>> subscribers = new ConcurrentHashMap<>();

    public <T extends Event> void subscribe(Class<T> eventType, EventListener<? super T> listener) {
        subscribers.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public <T extends Event> void unsubscribe(Class<T> eventType, EventListener<? super T> listener) {
        List<EventListener<?>> list = subscribers.get(eventType);
        if (list != null) {
            list.remove(listener);
        }
    }

    @SuppressWarnings("unchecked")
    public void publish(Event event) {
        Class<?> evClass = event.getClass();
        // Notificar a suscriptores cuyas clases sean asignables desde la clase del evento
        for (Map.Entry<Class<?>, CopyOnWriteArrayList<EventListener<?>>> entry : subscribers.entrySet()) {
            Class<?> key = entry.getKey();
            if (key.isAssignableFrom(evClass)) {
                for (EventListener listener : entry.getValue()) {
                    try {
                        listener.onEvent(event);
                    } catch (ClassCastException ex) {
                        // ignorar si el listener no encaja exactamente; en la práctica no debería ocurrir
                        ex.printStackTrace();
                    } catch (Exception ex) {
                        System.err.println("Error al notificar listener: " + ex.getMessage());
                        ex.printStackTrace();
                    }
                }
            }
        }
    }
}
