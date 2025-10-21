package taberna;

import java.util.ArrayList;
import java.util.List;

/**
 * Barra: suscriptor a PedidoRealizadoEvent y publicador de BebidaServidaEvent.
 * En este modo instantáneo no hay espera; la bebida se sirve inmediatamente.
 */
public class Barra {
    private final EventBus bus;
    private final EventListener<PedidoRealizadoEvent> pedidoListener;

    public Barra(EventBus bus) {
        this.bus = bus;
        this.pedidoListener = this::onPedidoRealizado;
        bus.subscribe(PedidoRealizadoEvent.class, pedidoListener);
    }

    private void onPedidoRealizado(PedidoRealizadoEvent ev) {
        List<String> bebidas = extraerBebidas(ev.getItems());
        for (String b : bebidas) {
            System.out.println("[Barra] Sirviendo bebida '" + b + "' a la mesa " + ev.getMesaId());
            BebidaServidaEvent bebidaEv = new BebidaServidaEvent(ev.getMesaId(), b);
            bus.publish(bebidaEv);
        }
    }

    private List<String> extraerBebidas(List<String> items) {
        // Regla simple: cualquier item que contenga palabras típicas de bebida
        List<String> out = new ArrayList<>();
        for (String it : items) {
            String low = it.toLowerCase();
            if (low.contains("cerveza") || low.contains("vino") || low.contains("refresco") || low.contains("cóctel") || low.contains("cocktail") || low.contains("cafe") || low.contains("café") ) {
                out.add(it);
            }
        }
        return out;
    }

    public void shutdown() {
        bus.unsubscribe(PedidoRealizadoEvent.class, pedidoListener);
    }
}
