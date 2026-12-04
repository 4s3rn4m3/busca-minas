package com.ups.buscaminas.controlador;

import com.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import com.ups.buscaminas.modelo.Coordenada;
import com.ups.buscaminas.modelo.EstadoPartida;
import com.ups.buscaminas.modelo.Partida;
import com.ups.buscaminas.persistencia.RepositorioPartidas;
import com.ups.buscaminas.vista.VistaConsola;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;

/** Controlador MVC: interpreta las acciones y coordina modelo, vista y persistencia. */
public final class JuegoControlador {
    private final VistaConsola vista;
    private final RepositorioPartidas repositorio;
    private final Path archivoPartida;

    public JuegoControlador(VistaConsola vista, RepositorioPartidas repositorio, Path archivoPartida) {
        this.vista = Objects.requireNonNull(vista, "La vista es obligatoria.");
        this.repositorio = Objects.requireNonNull(repositorio, "El repositorio es obligatorio.");
        this.archivoPartida = Objects.requireNonNull(archivoPartida, "La ruta de guardado es obligatoria.");
    }

    /** Ejecuta el ciclo principal de menús hasta que el usuario decide salir. */
    public void ejecutar() {
        vista.mostrarBienvenida();
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMenuPrincipal();
            int opcion = vista.leerOpcion();
            if (opcion == VistaConsola.FIN_ENTRADA) {
                continuar = false;
                break;
            }
            switch (opcion) {
                case 1 -> iniciarPartidaNueva();
                case 2 -> cargarPartida();
                case 3 -> continuar = false;
                default -> vista.mostrarMensaje("Opción no válida. Selecciona 1, 2 o 3.");
            }
        }
        vista.mostrarMensaje("Gracias por jugar.");
    }

    private void iniciarPartidaNueva() {
        String nombre = vista.leerNombreJugador();
        if (nombre.isBlank()) {
            nombre = "Jugador";
        }
        jugar(new Partida(nombre));
    }

    private void cargarPartida() {
        try {
            Partida partida = repositorio.cargar(archivoPartida);
            vista.mostrarMensaje("Partida de " + partida.getJugador().getNombre() + " cargada correctamente.");
            jugar(partida);
        } catch (IOException | ClassNotFoundException excepcion) {
            vista.mostrarMensaje("No se pudo cargar la partida: " + excepcion.getMessage());
        }
    }

    private void jugar(Partida partida) {
        while (!partida.estaTerminada()) {
            vista.mostrarMensaje("Jugador: " + partida.getJugador().getNombre()
                    + " | Casillas seguras descubiertas: "
                    + partida.getTablero().getCasillasSegurasReveladas()
                    + "/" + partida.getTablero().getCantidadCasillasSeguras());
            vista.mostrarTablero(partida.getTablero());
            vista.mostrarMenuPartida();

            int opcion = vista.leerOpcion();
            if (opcion == VistaConsola.FIN_ENTRADA) {
                vista.mostrarMensaje("Fin de entrada. Se regresa al menú principal.");
                return;
            }
            try {
                switch (opcion) {
                    case 1 -> partida.descubrir(leerCoordenada());
                    case 2 -> alternarBandera(partida);
                    case 3 -> guardarPartida(partida);
                    case 4 -> {
                        vista.mostrarMensaje("Regresando al menú principal.");
                        return;
                    }
                    default -> vista.mostrarMensaje("Opción no válida. Selecciona un número del 1 al 4.");
                }
            } catch (IllegalArgumentException | IllegalStateException excepcion) {
                vista.mostrarMensaje("No se pudo completar la acción: " + excepcion.getMessage());
            }
        }

        vista.mostrarTablero(partida.getTablero(), true);
        vista.mostrarResultado(partida.getEstado());
    }

    private Coordenada leerCoordenada() {
        String texto = vista.leerCoordenada();
        try {
            return Coordenada.desdeTexto(texto);
        } catch (CoordenadaInvalidaException excepcion) {
            throw excepcion;
        }
    }

    private void alternarBandera(Partida partida) {
        Coordenada coordenada = leerCoordenada();
        boolean marcada = partida.alternarBandera(coordenada);
        vista.mostrarMensaje(marcada
                ? "Bandera colocada en " + coordenada.aTexto() + "."
                : "Bandera retirada de " + coordenada.aTexto() + ".");
    }

    private void guardarPartida(Partida partida) {
        try {
            repositorio.guardar(partida, archivoPartida);
            vista.mostrarMensaje("Partida guardada en: " + archivoPartida.toAbsolutePath());
        } catch (IOException excepcion) {
            vista.mostrarMensaje("No se pudo guardar la partida: " + excepcion.getMessage());
        }
    }
}
