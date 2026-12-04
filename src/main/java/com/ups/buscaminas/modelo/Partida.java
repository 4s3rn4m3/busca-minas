package com.ups.buscaminas.modelo;

import com.ups.buscaminas.excepciones.PartidaTerminadaException;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/** Coordina el estado global del juego y aplica las condiciones de victoria y derrota. */
public final class Partida implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Jugador jugador;
    private final Tablero tablero;
    private EstadoPartida estado;

    /** Crea una partida nueva con un tablero aleatorio predeterminado. */
    public Partida(String nombreJugador) {
        this(new Jugador(nombreJugador), new Tablero());
    }

    /** Crea una partida nueva con el tablero recibido. */
    public Partida(String nombreJugador, Tablero tablero) {
        this(new Jugador(nombreJugador), tablero);
    }

    public Partida(Jugador jugador, Tablero tablero) {
        this.jugador = Objects.requireNonNull(jugador, "El jugador es obligatorio.");
        this.tablero = Objects.requireNonNull(tablero, "El tablero es obligatorio.");
        this.estado = EstadoPartida.EN_CURSO;
    }

    /** Descubre la casilla y actualiza el estado de la partida. */
    public void descubrir(Coordenada coordenada) {
        asegurarPartidaActiva();
        boolean encontroMina = tablero.revelar(coordenada);
        if (encontroMina) {
            estado = EstadoPartida.PERDIDA;
            tablero.revelarTodasLasMinas();
        } else if (tablero.todasLasCasillasSegurasEstanReveladas()) {
            estado = EstadoPartida.GANADA;
        }
    }

    /** Coloca o retira una bandera en una casilla cubierta. */
    public boolean alternarBandera(Coordenada coordenada) {
        asegurarPartidaActiva();
        return tablero.alternarBandera(coordenada);
    }

    private void asegurarPartidaActiva() {
        if (estado != EstadoPartida.EN_CURSO) {
            throw new PartidaTerminadaException("La partida ya terminó: " + estado + ".");
        }
    }

    /** Devuelve el jugador asociado a la partida. */
    public Jugador getJugador() {
        return jugador;
    }

    /** Devuelve el tablero administrado por esta partida. */
    public Tablero getTablero() {
        return tablero;
    }

    /** Devuelve el estado actual: en curso, ganada o perdida. */
    public EstadoPartida getEstado() {
        return estado;
    }

    /** Indica si la partida ya alcanzó una condición terminal. */
    public boolean estaTerminada() {
        return estado != EstadoPartida.EN_CURSO;
    }
}
