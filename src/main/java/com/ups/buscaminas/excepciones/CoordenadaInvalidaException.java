package com.ups.buscaminas.excepciones;

/** Indica que una coordenada no respeta el formato o los límites del tablero. */
public class CoordenadaInvalidaException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
