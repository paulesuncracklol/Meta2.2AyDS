package taberna;

/**
 * Sistema de sonido: suscriptor a BandaTocandoEvent.
 */
public class SistemaDeSonido {
    private final EventListener<BandaTocandoEvent> listener;

    public SistemaDeSonido(EventBus bus) {
        this.listener = this::onBandaTocando;
        bus.subscribe(BandaTocandoEvent.class, listener);
    }

    private void onBandaTocando(BandaTocandoEvent ev) {
        System.out.println("[Sonido] Ajustando ecualizador para: " + ev.getNombreCancion());
    }
}
