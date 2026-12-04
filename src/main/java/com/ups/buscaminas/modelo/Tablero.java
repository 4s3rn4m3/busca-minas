package com.ups.buscaminas.modelo;

import com.ups.buscaminas.excepciones.CasillaMarcadaException;
import com.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import com.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/** Modelo del tablero y responsable de la ubicación de minas y revelado. */
public final class Tablero implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    public static final int FILAS_PREDETERMINADAS = 10;
    public static final int COLUMNAS_PREDETERMINADAS = 10;
    public static final int MINAS_PREDETERMINADAS = 10;

    private final int filas;
    private final int columnas;
    private final int cantidadMinas;
    private final Casilla[][] casillas;
    private int casillasSegurasReveladas;

    /** Crea el tablero oficial de 10 × 10 con 10 minas aleatorias. */
    public Tablero() {
        this(FILAS_PREDETERMINADAS, COLUMNAS_PREDETERMINADAS,
                MINAS_PREDETERMINADAS, new Random());
    }

    /** Constructor con generador inyectable para que las pruebas sean reproducibles. */
    public Tablero(Random aleatorio) {
        this(FILAS_PREDETERMINADAS, COLUMNAS_PREDETERMINADAS,
                MINAS_PREDETERMINADAS, aleatorio);
    }

    public Tablero(int filas, int columnas, int cantidadMinas, Random aleatorio) {
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("El tablero debe tener dimensiones positivas.");
        }
        if (cantidadMinas < 1 || cantidadMinas >= filas * columnas) {
            throw new IllegalArgumentException("La cantidad de minas debe ser positiva y menor que el total de casillas.");
        }

        this.filas = filas;
        this.columnas = columnas;
        this.cantidadMinas = cantidadMinas;
        this.casillas = new Casilla[filas][columnas];
        this.casillasSegurasReveladas = 0;
        inicializarCasillas();
        colocarMinas(Objects.requireNonNull(aleatorio, "El generador aleatorio es obligatorio."));
        calcularNumerosAdyacentes();
    }

    private void inicializarCasillas() {
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                casillas[fila][columna] = new CasillaSegura();
            }
        }
    }

    private void colocarMinas(Random aleatorio) {
        List<Coordenada> posiciones = new ArrayList<>(filas * columnas);
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                posiciones.add(new Coordenada(fila, columna));
            }
        }

        for (int i = posiciones.size() - 1; i > 0; i--) {
            int indice = aleatorio.nextInt(i + 1);
            Coordenada temporal = posiciones.get(i);
            posiciones.set(i, posiciones.get(indice));
            posiciones.set(indice, temporal);
        }

        for (int i = 0; i < cantidadMinas; i++) {
            Coordenada posicion = posiciones.get(i);
            casillas[posicion.fila()][posicion.columna()] = new CasillaMinada();
        }
    }

    private void calcularNumerosAdyacentes() {
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                Casilla casilla = casillas[fila][columna];
                if (casilla instanceof CasillaSegura segura) {
                    segura.establecerMinasAdyacentes(contarMinasAlrededor(fila, columna));
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int columna) {
        int contador = 0;
        for (int desplazamientoFila = -1; desplazamientoFila <= 1; desplazamientoFila++) {
            for (int desplazamientoColumna = -1; desplazamientoColumna <= 1; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }
                int filaVecina = fila + desplazamientoFila;
                int columnaVecina = columna + desplazamientoColumna;
                if (estaDentroDelTablero(filaVecina, columnaVecina)
                        && casillas[filaVecina][columnaVecina].esMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    /** Devuelve una casilla para consulta; su estado solo puede cambiarse desde el modelo. */
    public Casilla obtenerCasilla(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "La coordenada es obligatoria.");
        try {
            return casillas[coordenada.fila()][coordenada.columna()];
        } catch (ArrayIndexOutOfBoundsException excepcion) {
            throw new CoordenadaInvalidaException(
                    "La coordenada " + coordenada.aTexto() + " está fuera del tablero.");
        }
    }

    /**
     * Descubre una casilla. Devuelve true cuando el jugador encuentra una mina.
     * Al descubrir un cero, expande automáticamente la región segura contigua.
     */
    public boolean revelar(Coordenada coordenada) {
        Casilla seleccionada = obtenerCasilla(coordenada);
        if (seleccionada.estaDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla " + coordenada.aTexto() + " ya está descubierta.");
        }
        if (seleccionada.estaMarcada()) {
            throw new CasillaMarcadaException(
                    "La casilla " + coordenada.aTexto() + " tiene una bandera. Retírala antes de descubrirla.");
        }

        if (seleccionada.esMina()) {
            seleccionada.cambiarEstado(EstadoCasilla.DESCUBIERTA);
            return true;
        }

        expandirZonaSegura(coordenada);
        return false;
    }

    private void expandirZonaSegura(Coordenada inicio) {
        ArrayDeque<Coordenada> pendientes = new ArrayDeque<>();
        pendientes.add(inicio);

        while (!pendientes.isEmpty()) {
            Coordenada actual = pendientes.removeFirst();
            Casilla casilla = obtenerCasilla(actual);
            if (casilla.estaDescubierta() || casilla.estaMarcada() || casilla.esMina()) {
                continue;
            }

            casilla.cambiarEstado(EstadoCasilla.DESCUBIERTA);
            casillasSegurasReveladas++;

            if (((CasillaSegura) casilla).getMinasAdyacentes() == 0) {
                agregarVecinosSeguros(actual, pendientes);
            }
        }
    }

    private void agregarVecinosSeguros(Coordenada centro, ArrayDeque<Coordenada> pendientes) {
        for (int desplazamientoFila = -1; desplazamientoFila <= 1; desplazamientoFila++) {
            for (int desplazamientoColumna = -1; desplazamientoColumna <= 1; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }
                int filaVecina = centro.fila() + desplazamientoFila;
                int columnaVecina = centro.columna() + desplazamientoColumna;
                if (estaDentroDelTablero(filaVecina, columnaVecina)) {
                    Casilla vecina = casillas[filaVecina][columnaVecina];
                    if (!vecina.estaDescubierta() && !vecina.estaMarcada() && !vecina.esMina()) {
                        pendientes.addLast(new Coordenada(filaVecina, columnaVecina));
                    }
                }
            }
        }
    }

    /** Coloca una bandera o la retira si ya existía. Devuelve true si quedó marcada. */
    /** Coloca o retira una bandera. Devuelve true si la casilla queda marcada. */
    public boolean alternarBandera(Coordenada coordenada) {
        Casilla casilla = obtenerCasilla(coordenada);
        if (casilla.estaDescubierta()) {
            throw new CasillaYaDescubiertaException(
                    "No se puede marcar la casilla " + coordenada.aTexto() + " porque ya está descubierta.");
        }

        if (casilla.estaMarcada()) {
            casilla.cambiarEstado(EstadoCasilla.CUBIERTA);
            return false;
        }

        casilla.cambiarEstado(EstadoCasilla.MARCADA);
        return true;
    }

    /** Descubre todas las minas, utilizado al finalizar una partida por derrota. */
    public void revelarTodasLasMinas() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.esMina()) {
                    casilla.cambiarEstado(EstadoCasilla.DESCUBIERTA);
                }
            }
        }
    }

    /** Indica si ya se descubrieron todas las casillas que no contienen minas. */
    public boolean todasLasCasillasSegurasEstanReveladas() {
        return casillasSegurasReveladas == filas * columnas - cantidadMinas;
    }

    public boolean esMinaEn(Coordenada coordenada) {
        return obtenerCasilla(coordenada).esMina();
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getCantidadMinas() {
        return cantidadMinas;
    }

    public int getCasillasSegurasReveladas() {
        return casillasSegurasReveladas;
    }

    public int getCantidadCasillasSeguras() {
        return filas * columnas - cantidadMinas;
    }

    private boolean estaDentroDelTablero(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }
}
