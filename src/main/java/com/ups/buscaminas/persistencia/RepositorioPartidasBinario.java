package com.ups.buscaminas.persistencia;

import com.ups.buscaminas.modelo.Partida;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

/** Persistencia binaria mediante serialización de objetos y escritura segura en archivo temporal. */
public final class RepositorioPartidasBinario implements RepositorioPartidas {
    private static final long TAMANO_MAXIMO_ARCHIVO = 1_048_576L;
    private static final long PROFUNDIDAD_MAXIMA = 20L;
    private static final long REFERENCIAS_MAXIMAS = 10_000L;

    @Override
    public void guardar(Partida partida, Path destino) throws IOException {
        Objects.requireNonNull(partida, "La partida es obligatoria.");
        Objects.requireNonNull(destino, "La ruta de destino es obligatoria.");

        Path rutaAbsoluta = destino.toAbsolutePath();
        Path directorio = rutaAbsoluta.getParent();
        if (directorio != null) {
            Files.createDirectories(directorio);
        }

        Path temporal = Files.createTempFile(directorio, "partida-", ".tmp");
        boolean reemplazado = false;
        try {
            try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(temporal))) {
                salida.writeObject(partida);
                salida.flush();
            }

            try {
                Files.move(temporal, rutaAbsoluta,
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException excepcion) {
                Files.move(temporal, rutaAbsoluta, StandardCopyOption.REPLACE_EXISTING);
            }
            reemplazado = true;
        } finally {
            if (!reemplazado) {
                Files.deleteIfExists(temporal);
            }
        }
    }

    @Override
    public Partida cargar(Path origen) throws IOException, ClassNotFoundException {
        Objects.requireNonNull(origen, "La ruta de origen es obligatoria.");
        if (!Files.isRegularFile(origen)) {
            throw new IOException("No existe un archivo de partida en: " + origen.toAbsolutePath());
        }
        if (Files.size(origen) > TAMANO_MAXIMO_ARCHIVO) {
            throw new IOException("El archivo de partida supera el tamaño permitido.");
        }

        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(origen))) {
            entrada.setObjectInputFilter(this::filtrarClase);
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Partida partida)) {
                throw new IOException("El archivo no contiene una partida válida.");
            }
            return partida;
        }
    }

    private ObjectInputFilter.Status filtrarClase(ObjectInputFilter.FilterInfo informacion) {
        if (informacion.depth() > PROFUNDIDAD_MAXIMA
                || informacion.references() > REFERENCIAS_MAXIMAS
                || informacion.streamBytes() > TAMANO_MAXIMO_ARCHIVO) {
            return ObjectInputFilter.Status.REJECTED;
        }

        Class<?> tipo = informacion.serialClass();
        if (tipo == null) {
            return ObjectInputFilter.Status.UNDECIDED;
        }
        while (tipo.isArray()) {
            tipo = tipo.getComponentType();
        }

        String nombre = tipo.getName();
        if (tipo.isPrimitive()
                || tipo.isEnum()
                || nombre.equals("java.lang.String")
                || nombre.equals("java.lang.Enum")
                || nombre.startsWith("com.ups.buscaminas.modelo.")) {
            return ObjectInputFilter.Status.ALLOWED;
        }
        return ObjectInputFilter.Status.REJECTED;
    }
}
