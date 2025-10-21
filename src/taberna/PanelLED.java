package taberna;

/**
 * Panel LED: suscriptor a Event.class para recibir todo tipo de eventos e imprimir notificaciones.
 */
public class PanelLED {
    private final EventListener<Event> listener;

    public PanelLED(EventBus bus) {
        this.listener = this::onAnyEvent;
        // Nos suscribimos a la interfaz base Event para recibir todos los eventos.
        bus.subscribe(Event.class, listener);
    }

    private void onAnyEvent(Event ev) {
        if (ev instanceof BebidaServidaEvent) {
            BebidaServidaEvent b = (BebidaServidaEvent) ev;
            System.out.println("[PANEL LED] ¡Nueva bebida servida en la Mesa " + b.getMesaId() + " -> " + b.getBebida() + "!") ;
        } else if (ev instanceof ComidaPreparadaEvent) {
            ComidaPreparadaEvent c = (ComidaPreparadaEvent) ev;
            System.out.println("[PANEL LED] ¡Comida lista para el Pedido " + c.getPedidoId() + " -> " + c.getPlato() + "!") ;
        } else if (ev instanceof BandaTocandoEvent) {
            BandaTocandoEvent b = (BandaTocandoEvent) ev;
            System.out.println("[PANEL LED] Ahora suena: '" + b.getNombreCancion() + "' por " + b.getNombreBanda());
        } else if (ev instanceof PedidoRealizadoEvent) {
            PedidoRealizadoEvent p = (PedidoRealizadoEvent) ev;
            System.out.println("[PANEL LED] Pedido recibido en mesa " + p.getMesaId() + ": " + p.getItems());
        } else {
            System.out.println("[PANEL LED] Evento recibido: " + ev.getClass().getSimpleName());
        }
    }
}
