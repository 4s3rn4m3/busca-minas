package model;

/** Se produce cuando se intenta modificar una casilla que ya fue descubierta. */
public class CasillaYaDescubiertaException extends IllegalStateException {
    private static final long serialVersionUID = 1L;

    public CasillaYaDescubiertaException(String mensaje) {
        super(mensaje);
    }
}
