package taberna;

/**
 * Evento inmutable: bebida servida.
 */
public final class BebidaServidaEvent implements Event {
    private final String mesaId;
    private final String bebida;

    public BebidaServidaEvent(String mesaId, String bebida) {
        this.mesaId = mesaId;
        this.bebida = bebida;
    }

    public String getMesaId() { return mesaId; }
    public String getBebida() { return bebida; }
}
