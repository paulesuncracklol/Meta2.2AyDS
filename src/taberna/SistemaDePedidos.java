package taberna;

import java.util.List;

/**
 * Publicador: Sistema de Pedidos.
 */
public class SistemaDePedidos {
    private final EventBus bus;

    public SistemaDePedidos(EventBus bus) {
        this.bus = bus;
    }

    public void recibirPedido(String mesaId, String pedidoId, List<String> items) {
        System.out.println("[Pedidos] Nuevo pedido en " + mesaId + ": " + items);
        PedidoRealizadoEvent ev = new PedidoRealizadoEvent(mesaId, pedidoId, items);
        bus.publish(ev);
    }
}
