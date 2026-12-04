package com.ups.buscaminas.modelo;

import java.io.Serial;
import java.io.Serializable;

/** Identidad del jugador asociada a una partida. */
public final class Jugador implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String nombre;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del jugador no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    /** Devuelve el nombre mostrado durante la partida. */
    public String getNombre() {
        return nombre;
    }
}
