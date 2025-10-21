package taberna;

/**
 * BONUS: Sistema de humo que se suscribe a BandaTocandoEvent y reacciona
 * solo si la canción es exactamente "Through the Fire and Flames".
 * Esta clase se puede añadir en Main sin modificar Banda ni EventBus.
 */
public class SistemaDeHumo {
    private final EventListener<BandaTocandoEvent> listener;

    public SistemaDeHumo(EventBus bus) {
        this.listener = this::onBandaTocando;
        bus.subscribe(BandaTocandoEvent.class, listener);
    }

    private void onBandaTocando(BandaTocandoEvent ev) {
        if ("Through the Fire and Flames".equals(ev.getNombreCancion())) {
            System.out.println("[Humo] ¡Activando efectos especiales para '" + ev.getNombreCancion() + "'!") ;
        }
    }
}
