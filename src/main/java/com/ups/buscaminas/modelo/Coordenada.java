package com.ups.buscaminas.modelo;

import com.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import java.io.Serial;
import java.io.Serializable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Coordenada de una casilla; la fila y la columna se almacenan desde cero. */
public record Coordenada(int fila, int columna) implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private static final Pattern FORMATO = Pattern.compile("^([A-J])(10|[1-9])$");

    public Coordenada {
        if (fila < 0 || columna < 0) {
            throw new CoordenadaInvalidaException("La fila y la columna deben ser positivas.");
        }
    }

    /**
     * Convierte entradas como A5 o J10 a índices de matriz.
     * El formato corresponde al tablero fijo de 10 x 10 del examen.
     */
    public static Coordenada desdeTexto(String entrada) {
        if (entrada == null) {
            throw new CoordenadaInvalidaException("La coordenada no puede estar vacía.");
        }

        Matcher matcher = FORMATO.matcher(entrada.trim().toUpperCase(Locale.ROOT));
        if (!matcher.matches()) {
            throw new CoordenadaInvalidaException(
                    "Coordenada inválida. Usa una fila de A a J y una columna de 1 a 10, por ejemplo A5.");
        }

        int fila = matcher.group(1).charAt(0) - 'A';
        int columna = Integer.parseInt(matcher.group(2)) - 1;
        return new Coordenada(fila, columna);
    }

    /** Devuelve la representación visible, por ejemplo A5 o J10. */
    public String aTexto() {
        return String.valueOf((char) ('A' + fila)) + (columna + 1);
    }
}
