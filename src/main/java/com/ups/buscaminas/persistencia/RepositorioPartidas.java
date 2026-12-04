package com.ups.buscaminas.persistencia;

import com.ups.buscaminas.modelo.Partida;
import java.io.IOException;
import java.nio.file.Path;

/** Contrato para guardar y recuperar partidas sin acoplar el modelo al formato del archivo. */
public interface RepositorioPartidas {
    /** Guarda el estado completo de una partida en la ruta indicada. */
    void guardar(Partida partida, Path destino) throws IOException;

    /** Recupera una partida previamente guardada. */
    Partida cargar(Path origen) throws IOException, ClassNotFoundException;
}
