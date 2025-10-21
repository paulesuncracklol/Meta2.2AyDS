package taberna;

/**
 * Banda: publicador de BandaTocandoEvent.
 * Aquí solo expone método para "tocar" una canción (sin temporizadores, modo instantáneo).
 */
public class Banda {
    private final EventBus bus;
    private final String nombre;

    public Banda(EventBus bus, String nombre) {
        this.bus = bus;
        this.nombre = nombre;
    }

    public void tocar(String nombreCancion, int duracionSegundos) {
        System.out.println("[Banda] " + nombre + " está tocando: '" + nombreCancion + "' (" + duracionSegundos + "s)") ;
        BandaTocandoEvent ev = new BandaTocandoEvent(nombre, nombreCancion, duracionSegundos);
        bus.publish(ev);
    }
}
