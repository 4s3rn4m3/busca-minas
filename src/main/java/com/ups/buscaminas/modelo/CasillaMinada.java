package com.ups.buscaminas.modelo;

import java.io.Serial;

/** Casilla que contiene una mina. */
public final class CasillaMinada extends Casilla {
    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    public String getContenidoVisible() {
        return "X";
    }
}
