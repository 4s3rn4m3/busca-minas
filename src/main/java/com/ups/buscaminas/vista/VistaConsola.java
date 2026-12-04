package com.ups.buscaminas.vista;

import com.ups.buscaminas.modelo.Casilla;
import com.ups.buscaminas.modelo.EstadoCasilla;
import com.ups.buscaminas.modelo.EstadoPartida;
import com.ups.buscaminas.modelo.Tablero;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Presenta el juego en consola y concentra la lectura de entradas del usuario. */
public final class VistaConsola {
    public static final int FIN_ENTRADA = Integer.MIN_VALUE;

    private final Scanner entrada;

    public VistaConsola() {
        this(new Scanner(System.in));
    }

    public VistaConsola(Scanner entrada) {
        this.entrada = entrada;
    }

    public void mostrarBienvenida() {
        System.out.println("========================================");
        System.out.println("             BUSCAMINAS POO             ");
        System.out.println("       Universidad Politécnica Salesiana");
        System.out.println("========================================");
    }

    public void mostrarMenuPrincipal() {
        System.out.println("\nMENÚ PRINCIPAL");
        System.out.println("1. Nueva partida");
        System.out.println("2. Cargar partida guardada");
        System.out.println("3. Salir");
    }

    public void mostrarMenuPartida() {
        System.out.println("\n¿Qué deseas hacer?");
        System.out.println("1. Descubrir una casilla");
        System.out.println("2. Marcar / retirar una bandera");
        System.out.println("3. Guardar partida");
        System.out.println("4. Volver al menú principal");
    }

    /**
     * Lee una opción entera. Si el tipo de entrada no es válido, consume la línea
     * incorrecta y devuelve -1 para que el controlador solicite otra opción.
     */
    public int leerOpcion() {
        System.out.print("Opción: ");
        try {
            int opcion = entrada.nextInt();
            entrada.nextLine();
            return opcion;
        } catch (InputMismatchException excepcion) {
            entrada.nextLine();
            System.out.println("Entrada inválida: debes introducir un número.");
            return -1;
        } catch (NoSuchElementException excepcion) {
            return FIN_ENTRADA;
        }
    }

    public String leerNombreJugador() {
        System.out.print("Nombre del jugador: ");
        try {
            return entrada.nextLine().trim();
        } catch (NoSuchElementException excepcion) {
            return "Jugador";
        }
    }

    public String leerCoordenada() {
        System.out.print("Coordenada (por ejemplo A5 o J10): ");
        try {
            return entrada.nextLine().trim();
        } catch (NoSuchElementException excepcion) {
            return "";
        }
    }

    public void mostrarTablero(Tablero tablero) {
        mostrarTablero(tablero, false);
    }

    public void mostrarTablero(Tablero tablero, boolean revelarMinas) {
        System.out.println();
        System.out.print("     ");
        for (int columna = 1; columna <= tablero.getColumnas(); columna++) {
            System.out.printf("%2d ", columna);
        }
        System.out.println();

        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            System.out.printf("  %c  ", 'A' + fila);
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(
                        new com.ups.buscaminas.modelo.Coordenada(fila, columna));
                String simbolo;
                if (casilla.getEstado() == EstadoCasilla.MARCADA) {
                    simbolo = "F";
                } else if (casilla.getEstado() == EstadoCasilla.DESCUBIERTA
                        || (revelarMinas && casilla.esMina())) {
                    simbolo = casilla.getContenidoVisible();
                } else {
                    simbolo = "#";
                }
                System.out.printf("%2s ", simbolo);
            }
            System.out.println();
        }
        System.out.println("Leyenda: # cubierta | F bandera | X mina | V vacío | 1-8 minas cercanas");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarResultado(EstadoPartida estado) {
        switch (estado) {
            case GANADA -> System.out.println("¡Felicidades! Has descubierto todas las casillas seguras. ¡Ganaste!");
            case PERDIDA -> System.out.println("Has descubierto una mina. Fin de la partida.");
            case EN_CURSO -> System.out.println("La partida continúa.");
        }
    }
}
