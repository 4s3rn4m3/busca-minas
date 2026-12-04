# Diseño y trazabilidad de requisitos

## Decisiones de diseño

1. **Tamaño predeterminado fijo:** `Tablero()` crea 10 × 10 casillas y 10 minas, como solicita el examen. El constructor que recibe dimensiones y un `Random` facilita pruebas reproducibles; no cambia la configuración que utiliza el juego normal.
2. **Casilla abstracta:** `Casilla` define el comportamiento común. `CasillaMinada` y `CasillaSegura` especializan la información y el contenido visible.
3. **Reglas en el modelo:** ni la vista ni el controlador calculan minas adyacentes, expanden zonas seguras o determinan la victoria.
4. **Separación MVC:** la vista solo muestra/lee; el controlador interpreta las opciones; el modelo conserva el estado y las reglas.
5. **Persistencia mediante interfaz:** el controlador consume `RepositorioPartidas`, no depende de detalles internos de `ObjectOutputStream`.
6. **Serialización filtrada:** el archivo de carga se limita por tamaño, profundidad, número de referencias y tipos permitidos.
7. **Aleatoriedad inyectada:** las pruebas proporcionan semillas fijas para comprobar comportamientos de forma reproducible.

## Trazabilidad de requisitos del examen

| Requisito | Implementación / evidencia |
|---|---|
| Tablero 10 × 10 con 10 minas | `Tablero()` y constantes predeterminadas. |
| Minas aleatorias sin repetir posición | `Tablero.colocarMinas`. |
| Números en las 8 posiciones vecinas | `Tablero.calcularNumerosAdyacentes` y `contarMinasAlrededor`. |
| Coordenadas tipo A5 | `Coordenada.desdeTexto`. |
| Revelado automático de ceros | `Tablero.expandirZonaSegura`. |
| Banderas | `Tablero.alternarBandera` y `Partida.alternarBandera`. |
| Victoria y derrota | `Partida.descubrir` y `EstadoPartida`. |
| Clases, encapsulamiento, herencia y polimorfismo | `Casilla`, `CasillaMinada`, `CasillaSegura`, `Tablero`, `Partida`. |
| Interfaces | `RepositorioPartidas`. |
| Asociación entre tablero y casillas | `Tablero` contiene `Casilla[][]`. |
| Diagrama UML | `DIAGRAMA_CLASES.puml`. |
| MVC | paquetes `modelo`, `vista` y `controlador`. |
| Excepciones de entrada | `InputMismatchException`, `CoordenadaInvalidaException`. |
| Excepciones de dominio | excepciones personalizadas en `excepciones`. |
| Control de índices | `Tablero.obtenerCasilla` captura `ArrayIndexOutOfBoundsException`. |
| Guardar/cargar en binario | `RepositorioPartidasBinario`. |
| Código limpio | KISS como técnica principal; responsabilidades pequeñas y nombres explícitos. |
| Pruebas unitarias | `PruebasUnitariasTest` con JUnit 5 y `mvn test`. |
| TDD | ver `GUIA_TDD.md`; el ciclo temporal debe quedar demostrado en commits reales. |
| README y GitHub | `README.md` y `GUIA_GITHUB.md`; el equipo debe publicar el remoto. |

## Límites de lo que puede demostrarse desde el código

La implementación y las pruebas pueden revisarse localmente. Sin embargo, el código por sí solo no demuestra que cuatro estudiantes hayan colaborado, que cada uno haya realizado dos commits en fechas diferentes, ni que las pruebas se hayan escrito antes que la implementación. Esos puntos requieren el historial real del repositorio y la participación efectiva del equipo.
