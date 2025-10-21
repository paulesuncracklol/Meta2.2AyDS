package taberna;

/**
 * Cocina: suscriptor a PedidoRealizadoEvent y publicador de ComidaPreparadaEvent.
 * En modo instantáneo la comida se marca como lista inmediatamente.
 */
public class Cocina {
    private final EventBus bus;
    private final EventListener<PedidoRealizadoEvent> pedidoListener;

    public Cocina(EventBus bus) {
        this.bus = bus;
        this.pedidoListener = this::onPedidoRealizado;
        bus.subscribe(PedidoRealizadoEvent.class, pedidoListener);
    }

    private void onPedidoRealizado(PedidoRealizadoEvent ev) {
        ev.getItems().stream()
          .filter(item -> esComida(item))
          .forEach(item -> {
              System.out.println("[Cocina] Preparando plato '" + item + "' (pedido " + ev.getPedidoId() + ")");
              ComidaPreparadaEvent foodEv = new ComidaPreparadaEvent(ev.getPedidoId(), item);
              bus.publish(foodEv);
          });
    }

    private boolean esComida(String item) {
        String low = item.toLowerCase();
        return low.contains("hamburguesa") || low.contains("pizza") || low.contains("ensalada") || low.contains("taco") || low.contains("pollo") || low.contains("papas") || low.contains("patata");
    }

    public void shutdown() {
        bus.unsubscribe(PedidoRealizadoEvent.class, pedidoListener);
    }
}
