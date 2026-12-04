import controller.JuegoControlador;
import model.RepositorioPartidasBinario;
import view.VistaConsola;
import java.nio.file.Path;

/** Punto de entrada de la aplicación. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        JuegoControlador controlador = new JuegoControlador(
                vista,
                new RepositorioPartidasBinario(),
                Path.of("partidas", "partida-guardada.dat"));
        controlador.ejecutar();
    }
}
