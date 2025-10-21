package taberna;

import java.util.Arrays;

/**
 * Demo del flujo de eventos en modo instantáneo.
 */
public class Main {
    public static void main(String[] args) {
        EventBus bus = new EventBus();

        // Componentes
        SistemaDePedidos pedidos = new SistemaDePedidos(bus);
        Barra barra = new Barra(bus);
        Cocina cocina = new Cocina(bus);
        Banda banda = new Banda(bus, "Los Seguidores de Dijkstra");
        SistemaDeSonido sonido = new SistemaDeSonido(bus);
        PanelLED panel = new PanelLED(bus);

        // BONUS: agregamos SistemaDeHumo sin tocar Banda ni EventBus
        SistemaDeHumo humo = new SistemaDeHumo(bus);

        // Flujo de ejemplo: Pedido
        pedidos.recibirPedido("Mesa 5", "pedido_123", Arrays.asList("Cerveza artesanal", "Hamburguesa doble"));

        // Banda toca una canción (instantáneo)
        banda.tocar("El Algoritmo del Amor", 180);

        // Banda toca la canción especial que activa el humo (demostración del bonus)
        banda.tocar("Through the Fire and Flames", 300);

        System.out.println("--- Demo completada ---");
    }
}
