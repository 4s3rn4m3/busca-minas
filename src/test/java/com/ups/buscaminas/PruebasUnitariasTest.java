package com.ups.buscaminas;

import com.ups.buscaminas.excepciones.CasillaMarcadaException;
import com.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import com.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import com.ups.buscaminas.excepciones.PartidaTerminadaException;
import com.ups.buscaminas.modelo.Casilla;
import com.ups.buscaminas.modelo.CasillaSegura;
import com.ups.buscaminas.modelo.Coordenada;
import com.ups.buscaminas.modelo.EstadoCasilla;
import com.ups.buscaminas.modelo.EstadoPartida;
import com.ups.buscaminas.modelo.Partida;
import com.ups.buscaminas.modelo.Tablero;
import com.ups.buscaminas.vista.VistaConsola;
import com.ups.buscaminas.persistencia.RepositorioPartidasBinario;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import java.util.Scanner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Pruebas unitarias JUnit 5 para las reglas principales del juego. */
public final class PruebasUnitariasTest {

    @Test
    @DisplayName("Valida el formato y los límites de las coordenadas")
    void probarFormatoDeCoordenadas() {
        Coordenada a5 = Coordenada.desdeTexto("a5");
        verificar(a5.fila() == 0 && a5.columna() == 4, "A5 debe convertirse a (0, 4).");
        verificar("J10".equals(Coordenada.desdeTexto(" J10 ").aTexto()), "J10 debe conservar su representación.");
        esperarExcepcion(CoordenadaInvalidaException.class,
                () -> Coordenada.desdeTexto("K2"), "Debe rechazarse una fila fuera del tablero.");
        esperarExcepcion(CoordenadaInvalidaException.class,
                () -> Coordenada.desdeTexto("A11"), "Debe rechazarse una columna fuera del tablero.");
    }

    @Test
    @DisplayName("Inicialización del tablero y cálculo de números adyacentes")
    void probarInicializacionYNumeros() {
        Tablero tablero = new Tablero(new Random(12345));
        int minasEncontradas = 0;
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Coordenada coordenada = new Coordenada(fila, columna);
                if (tablero.esMinaEn(coordenada)) {
                    minasEncontradas++;
                } else {
                    int esperado = contarMinasAlrededor(tablero, fila, columna);
                    Casilla casilla = tablero.obtenerCasilla(coordenada);
                    verificar(casilla instanceof CasillaSegura, "Una casilla sin mina debe ser segura.");
                    verificar(((CasillaSegura) casilla).getMinasAdyacentes() == esperado,
                            "El número de minas adyacentes debe coincidir.");
                }
            }
        }
        verificar(minasEncontradas == 10, "El tablero predeterminado debe contener exactamente 10 minas.");
        verificar(tablero.getCantidadCasillasSeguras() == 90, "El tablero debe contener 90 casillas seguras.");

        Tablero rectangular = new Tablero(5, 7, 4, new Random(3));
        verificar(rectangular.getFilas() == 5 && rectangular.getColumnas() == 7,
                "El constructor debe permitir tableros de prueba de dimensiones controladas.");
    }

    @Test
    @DisplayName("Colocación de banderas y excepciones de casillas")
    void probarBanderasYExcepciones() {
        Tablero tablero = new Tablero(new Random(9));
        Coordenada coordenada = encontrarCasillaSegura(tablero);
        verificar(tablero.alternarBandera(coordenada), "La primera acción debe colocar una bandera.");
        verificar(tablero.obtenerCasilla(coordenada).getEstado() == EstadoCasilla.MARCADA,
                "La bandera debe cambiar el estado de la casilla.");
        esperarExcepcion(CasillaMarcadaException.class,
                () -> tablero.revelar(coordenada), "No debe descubrirse una casilla marcada.");
        verificar(!tablero.alternarBandera(coordenada), "La segunda acción debe retirar la bandera.");
        tablero.revelar(coordenada);
        esperarExcepcion(CasillaYaDescubiertaException.class,
                () -> tablero.alternarBandera(coordenada), "No debe marcarse una casilla descubierta.");
        esperarExcepcion(CoordenadaInvalidaException.class,
                () -> tablero.obtenerCasilla(new Coordenada(10, 0)),
                "El tablero debe convertir un índice fuera de rango en una excepción de dominio.");
    }

    @Test
    @DisplayName("Expansión automática de regiones seguras")
    void probarExpansionDeCeros() {
        Tablero tablero = new Tablero(new Random(27));
        Coordenada cero = null;
        for (int fila = 0; fila < tablero.getFilas() && cero == null; fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(new Coordenada(fila, columna));
                if (casilla instanceof CasillaSegura segura && segura.getMinasAdyacentes() == 0) {
                    cero = new Coordenada(fila, columna);
                    break;
                }
            }
        }
        verificar(cero != null, "La distribución de prueba debe contener al menos una casilla con cero minas cercanas.");
        verificar(!tablero.revelar(cero), "Revelar un cero no debe producir una derrota.");
        verificar(tablero.obtenerCasilla(cero).estaDescubierta(), "La casilla inicial debe quedar descubierta.");
        verificar(tablero.getCasillasSegurasReveladas() > 1,
                "Revelar un cero debe expandir la región segura adyacente.");

        int descubiertas = 0;
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(new Coordenada(fila, columna));
                if (casilla.estaDescubierta()) {
                    verificar(!casilla.esMina(), "La expansión automática nunca debe revelar una mina.");
                    descubiertas++;
                }
            }
        }
        verificar(descubiertas == tablero.getCasillasSegurasReveladas(),
                "El contador de casillas seguras reveladas debe ser consistente.");
    }

    @Test
    @DisplayName("Condiciones de victoria y derrota")
    void probarVictoriaYDerrota() {
        Partida victoria = new Partida("Prueba", new Tablero(new Random(123)));
        Tablero tableroVictoria = victoria.getTablero();
        for (int fila = 0; fila < tableroVictoria.getFilas(); fila++) {
            for (int columna = 0; columna < tableroVictoria.getColumnas(); columna++) {
                Coordenada coordenada = new Coordenada(fila, columna);
                if (!tableroVictoria.esMinaEn(coordenada)
                        && !tableroVictoria.obtenerCasilla(coordenada).estaDescubierta()) {
                    victoria.descubrir(coordenada);
                }
            }
        }
        verificar(victoria.getEstado() == EstadoPartida.GANADA,
                "La partida debe ganarse al descubrir todas las casillas seguras.");
        esperarExcepcion(PartidaTerminadaException.class,
                () -> victoria.alternarBandera(new Coordenada(0, 0)),
                "No deben permitirse acciones después de ganar.");

        Partida derrota = new Partida("Prueba", new Tablero(new Random(456)));
        Coordenada mina = encontrarMina(derrota.getTablero());
        derrota.descubrir(mina);
        verificar(derrota.getEstado() == EstadoPartida.PERDIDA,
                "Descubrir una mina debe terminar la partida con derrota.");
        esperarExcepcion(PartidaTerminadaException.class,
                () -> derrota.descubrir(encontrarCasillaSegura(derrota.getTablero())),
                "No deben permitirse descubrimientos después de perder.");
    }

    @Test
    @DisplayName("Manejo de una opción no numérica en el menú")
    void probarEntradaNoNumerica() {
        VistaConsola vista = new VistaConsola(new Scanner("texto-invalido\n2\n"));
        verificar(vista.leerOpcion() == -1,
                "Una opción que no sea numérica debe manejarse sin interrumpir el programa.");
        verificar(vista.leerOpcion() == 2,
                "Después de descartar la entrada inválida, debe poder leerse la siguiente opción.");
        VistaConsola sinEntrada = new VistaConsola(new Scanner(""));
        verificar(sinEntrada.leerOpcion() == VistaConsola.FIN_ENTRADA,
                "El fin de entrada debe detectarse sin seleccionar una opción del menú.");
    }

    @Test
    @DisplayName("Guardado y recuperación binaria de una partida")
    void probarPersistenciaBinaria() throws Exception {
        Path directorioTemporal = Files.createTempDirectory("buscaminas-test-");
        Path archivo = directorioTemporal.resolve("partida.dat");
        RepositorioPartidasBinario repositorio = new RepositorioPartidasBinario();
        Partida original = new Partida("Persistencia", new Tablero(new Random(78)));
        Coordenada segura = encontrarCasillaSegura(original.getTablero());
        original.alternarBandera(segura);

        repositorio.guardar(original, archivo);
        Partida recuperada = repositorio.cargar(archivo);
        verificar(recuperada.getJugador().getNombre().equals("Persistencia"),
                "La serialización debe conservar al jugador.");
        verificar(recuperada.getTablero().getCantidadMinas() == 10,
                "La serialización debe conservar la configuración del tablero.");
        verificar(recuperada.getTablero().obtenerCasilla(segura).estaMarcada(),
                "La serialización debe conservar los estados de las casillas.");

        Files.deleteIfExists(archivo);
        Files.deleteIfExists(directorioTemporal);
    }

    private static int contarMinasAlrededor(Tablero tablero, int fila, int columna) {
        int contador = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int f = fila + df;
                int c = columna + dc;
                if ((df != 0 || dc != 0) && f >= 0 && f < tablero.getFilas()
                        && c >= 0 && c < tablero.getColumnas()
                        && tablero.esMinaEn(new Coordenada(f, c))) {
                    contador++;
                }
            }
        }
        return contador;
    }

    private static Coordenada encontrarCasillaSegura(Tablero tablero) {
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Coordenada coordenada = new Coordenada(fila, columna);
                if (!tablero.esMinaEn(coordenada)) {
                    return coordenada;
                }
            }
        }
        throw new AssertionError("No existe una casilla segura.");
    }

    private static Coordenada encontrarMina(Tablero tablero) {
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Coordenada coordenada = new Coordenada(fila, columna);
                if (tablero.esMinaEn(coordenada)) {
                    return coordenada;
                }
            }
        }
        throw new AssertionError("No existe una mina.");
    }

    private static void verificar(boolean condicion, String mensaje) {
        assertTrue(condicion, mensaje);
    }

    private static void esperarExcepcion(Class<? extends Throwable> tipoEsperado,
            Runnable accion, String mensaje) {
        assertThrows(tipoEsperado, accion::run, mensaje);
    }
}
