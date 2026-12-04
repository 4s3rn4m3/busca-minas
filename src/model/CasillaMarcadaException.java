package model;

/** Se produce cuando se intenta descubrir una casilla que tiene una bandera. */
public class CasillaMarcadaException extends IllegalStateException {
    private static final long serialVersionUID = 1L;

    public CasillaMarcadaException(String mensaje) {
        super(mensaje);
    }
}
