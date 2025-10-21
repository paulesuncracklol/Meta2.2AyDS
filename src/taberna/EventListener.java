package taberna;

/**
 * Listener simple para recibir eventos.
 */
@FunctionalInterface
public interface EventListener<T extends Event> {
    void onEvent(T event);
}
