package com.ups.buscaminas.excepciones;

/** Impide ejecutar acciones cuando la partida ya terminó. */
public class PartidaTerminadaException extends IllegalStateException {
    private static final long serialVersionUID = 1L;

    public PartidaTerminadaException(String mensaje) {
        super(mensaje);
    }
}
