package com.ups.buscaminas.modelo;

import java.io.Serial;

/** Casilla sin mina que conoce cuántas minas tiene alrededor. */
public final class CasillaSegura extends Casilla {
    @Serial
    private static final long serialVersionUID = 1L;

    private int minasAdyacentes;

    @Override
    public boolean esMina() {
        return false;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    @Override
    public String getContenidoVisible() {
        return minasAdyacentes == 0 ? "V" : Integer.toString(minasAdyacentes);
    }

    void establecerMinasAdyacentes(int cantidad) {
        if (cantidad < 0 || cantidad > 8) {
            throw new IllegalArgumentException("La cantidad de minas adyacentes debe estar entre 0 y 8.");
        }
        this.minasAdyacentes = cantidad;
    }
}
