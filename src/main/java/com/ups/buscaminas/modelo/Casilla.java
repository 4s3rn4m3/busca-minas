package com.ups.buscaminas.modelo;

import java.io.Serial;
import java.io.Serializable;

/** Elemento abstracto del tablero. Las subclases definen su contenido. */
public abstract class Casilla implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private EstadoCasilla estado;

    protected Casilla() {
        this.estado = EstadoCasilla.CUBIERTA;
    }

    /** Devuelve si la casilla está cubierta, descubierta o marcada. */
    public EstadoCasilla getEstado() {
        return estado;
    }

    /** Indica si el jugador ya descubrió su contenido. */
    public boolean estaDescubierta() {
        return estado == EstadoCasilla.DESCUBIERTA;
    }

    /** Indica si el jugador colocó una bandera en la casilla. */
    public boolean estaMarcada() {
        return estado == EstadoCasilla.MARCADA;
    }

    /** Informa si el contenido de la casilla es una mina. */
    public abstract boolean esMina();

    /** Símbolo que representa el contenido cuando la casilla está descubierta. */
    /** Devuelve el símbolo que debe mostrarse cuando se revela la casilla. */
    public abstract String getContenidoVisible();

    final void cambiarEstado(EstadoCasilla nuevoEstado) {
        this.estado = nuevoEstado;
    }
}
