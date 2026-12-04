# Buscaminas en consola — Programación Orientada a Objetos

**Universidad Politécnica Salesiana**  
**Asignatura:** Programación Orientada a Objetos (POO)  
**Lenguaje:** Java 17 o superior  
**Tipo de aplicación:** juego de consola con arquitectura MVC

## 1. Descripción

Este proyecto implementa una versión de Buscaminas para consola. El tablero predeterminado tiene **10 filas, 10 columnas y 10 minas** ubicadas aleatoriamente. El jugador gana cuando descubre todas las casillas seguras y pierde cuando descubre una mina.

El proyecto está organizado para aplicar los conceptos solicitados en el examen: clases y objetos, encapsulamiento, herencia, polimorfismo, interfaces, asociaciones, patrón MVC, excepciones propias, serialización binaria, pruebas automatizadas y código limpio.

## 2. Funcionalidades

- Generación aleatoria de 10 minas en un tablero de 10 × 10, sin repetir posiciones.
- Cálculo de minas adyacentes, incluidas las diagonales.
- Selección de casillas mediante coordenadas como `A5` o `J10`.
- Expansión automática de las casillas seguras conectadas cuando se descubre una casilla con cero minas adyacentes.
- Colocación y retirada de banderas para señalar posibles minas.
- Detección de victoria y derrota.
- Visualización del tablero después de cada acción.
- Guardado y recuperación del estado completo de la partida mediante serialización de objetos en un archivo binario.
- Pruebas automatizadas ejecutables sin instalar bibliotecas externas.

### Símbolos del tablero

| Símbolo | Significado |
|---|---|
| `#` | Casilla cubierta |
| `F` | Casilla marcada con una bandera |
| `X` | Mina descubierta |
| `V` | Casilla segura descubierta con cero minas adyacentes |
| `1` a `8` | Número de minas en las casillas vecinas |

## 3. Requisitos previos

- JDK 17 o superior (el proyecto se compila con compatibilidad Java 17).
- Terminal de Linux, macOS o Windows.
- No se necesita Maven, Gradle ni conexión a Internet para compilar, jugar o ejecutar las pruebas.

Comprueba la instalación de Java:

```bash
java -version
javac -version
```

## 4. Compilar y ejecutar

### Linux / macOS

Desde la carpeta raíz del proyecto:

```bash
chmod +x run.sh test.sh clean.sh
./run.sh
```

El script `run.sh` compila los archivos de `src/main/java` y ejecuta la clase `com.ups.buscaminas.Main`. Los archivos compilados se guardan en `build/classes/`.

### Windows (PowerShell)

Desde la carpeta raíz del proyecto:

```powershell
New-Item -ItemType Directory -Force build\classes | Out-Null
$files = Get-ChildItem -Recurse src\main\java -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -encoding UTF-8 -d build\classes $files
java -Dfile.encoding=UTF-8 -cp build\classes com.ups.buscaminas.Main
```

## 5. Cómo jugar

Al iniciar se muestra el menú principal:

```text
MENÚ PRINCIPAL
1. Nueva partida
2. Cargar partida guardada
3. Salir
```

Al crear una partida, escribe el nombre del jugador. Durante el juego se muestra el tablero y este menú:

```text
1. Descubrir una casilla
2. Marcar / retirar una bandera
3. Guardar partida
4. Volver al menú principal
```

Para descubrir una casilla o colocar/retirar una bandera, introduce su coordenada. Ejemplos válidos: `A5`, `B10`, `J1` y `J10`. Las letras identifican las filas y los números identifican las columnas.

Una casilla marcada con `F` no se puede descubrir hasta retirar su bandera. Si se descubre una mina, la partida termina. Si se descubren las 90 casillas seguras, se gana.

### Ejemplo de tablero

```text
       1  2  3  4  5  6  7  8  9 10
  A    #  #  #  #  #  #  #  #  #  #
  B    #  #  #  #  #  #  #  #  #  #
  C    #  #  #  #  #  #  #  #  #  #
  D    #  #  #  #  #  #  #  #  #  #
  E    #  #  #  #  #  #  #  #  #  #
  F    #  #  #  #  #  #  #  #  #  #
  G    #  #  #  #  #  #  #  #  #  #
  H    #  #  #  #  #  #  #  #  #  #
  I    #  #  #  #  #  #  #  #  #  #
  J    #  #  #  #  #  #  #  #  #  #
```

La distribución real de minas y los números que aparecen después de descubrir casillas dependen de la generación aleatoria.

## 6. Guardado y carga de partidas

La opción **Guardar partida** escribe el estado actual en:

```text
partidas/partida-guardada.dat
```

Desde el menú principal, selecciona **Cargar partida guardada** para continuar. La carpeta y el archivo se crean automáticamente al guardar.

La persistencia se implementa mediante `ObjectOutputStream` y `ObjectInputStream`. La escritura se realiza primero en un archivo temporal y después se reemplaza el destino, para reducir el riesgo de dejar un guardado incompleto. La lectura aplica un filtro de deserialización que limita tamaño, profundidad, referencias y clases permitidas.

El archivo `.dat` es binario; no debe editarse manualmente. No se deben cargar archivos de partidas provenientes de fuentes desconocidas.

## 7. Pruebas automatizadas

Ejecuta las pruebas desde la raíz:

```bash
./test.sh
```

En Windows se pueden compilar y ejecutar las pruebas con:

```powershell
New-Item -ItemType Directory -Force build\test-classes | Out-Null
$files = Get-ChildItem -Recurse src\main\java,src\test\java -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -encoding UTF-8 -d build\test-classes $files
java -Dfile.encoding=UTF-8 -ea -cp build\test-classes com.ups.buscaminas.PruebasUnitarias
```

La batería comprueba, entre otros aspectos:

1. Conversión y validación de coordenadas.
2. Cantidad de minas y cálculo de números adyacentes.
3. Colocación y retirada de banderas.
4. Excepciones por acciones no permitidas.
5. Expansión automática de zonas seguras.
6. Condiciones de victoria y derrota.
7. Conservación del jugador, tablero y banderas al guardar y cargar.

Las pruebas usan únicamente el JDK y un generador aleatorio con semilla fija para que los escenarios sean reproducibles. Están en `src/test/java/com/ups/buscaminas/PruebasUnitarias.java`.

### Aplicación de TDD

La suite deja automatizados los comportamientos que deben verificarse al modificar el juego. Para evidenciar el ciclo **Rojo–Verde–Refactor** en el historial de Git, el equipo debe registrar primero una prueba que falle, después la implementación que la haga pasar y finalmente los cambios de refactorización. La presencia de pruebas en el proyecto no sustituye la evidencia cronológica de ese proceso en los commits.

## 8. Arquitectura y organización del código

Se utiliza MVC para separar responsabilidades:

- **Modelo (`modelo`):** estado del juego, tablero, casillas, jugador, coordenadas y reglas de victoria/derrota.
- **Vista (`vista`):** menús, tablero en consola y lectura de entradas.
- **Controlador (`controlador`):** recibe las opciones del jugador y coordina el modelo, la vista y el repositorio.
- **Persistencia (`persistencia`):** contrato de almacenamiento y su implementación binaria.
- **Excepciones (`excepciones`):** errores específicos del dominio del juego.

### Estructura de carpetas

```text
minesweeper/
├── README.md
├── .gitignore
├── run.sh
├── test.sh
├── clean.sh
├── docs/
│   ├── DIAGRAMA_CLASES.puml
│   ├── DISENO_Y_REQUISITOS.md
│   ├── GUIA_GITHUB.md
│   └── GUIA_TDD.md
└── src/
    ├── main/java/com/ups/buscaminas/
    │   ├── Main.java
    │   ├── controlador/
    │   ├── excepciones/
    │   ├── modelo/
    │   ├── persistencia/
    │   └── vista/
    └── test/java/com/ups/buscaminas/
        └── PruebasUnitarias.java
```

## 9. Conceptos de POO aplicados

| Concepto | Aplicación en el proyecto |
|---|---|
| Clases y objetos | `Partida`, `Tablero`, `Jugador`, `Casilla` y sus objetos. |
| Encapsulamiento | Atributos privados; el estado de las casillas cambia a través del tablero. |
| Herencia | `CasillaMinada` y `CasillaSegura` heredan de `Casilla`. |
| Polimorfismo | El tablero manipula objetos `Casilla` y consulta `esMina()` / `getContenidoVisible()` sin depender de una única subclase. |
| Interfaces | `RepositorioPartidas` define el contrato de persistencia. |
| Asociación | `Partida` contiene un `Jugador` y un `Tablero`; `Tablero` administra una matriz de `Casilla`. |
| Dependencia | El controlador depende de las abstracciones de vista y repositorio que coordina. |
| MVC | `modelo`, `vista` y `controlador` mantienen responsabilidades separadas. |

El diagrama UML se encuentra en `docs/DIAGRAMA_CLASES.puml`. Puede abrirse con PlantUML o incorporarse a la documentación del equipo.

## 10. Excepciones

Se definen las siguientes excepciones de dominio:

- `CoordenadaInvalidaException`: coordenadas con formato o límites incorrectos.
- `CasillaYaDescubiertaException`: intento de volver a descubrir o marcar una casilla descubierta.
- `CasillaMarcadaException`: intento de descubrir una casilla que todavía tiene bandera.
- `PartidaTerminadaException`: intento de actuar después de ganar o perder.

La vista controla `InputMismatchException` cuando el usuario introduce una opción no numérica. El acceso a la matriz en el modelo controla `ArrayIndexOutOfBoundsException` y comunica el problema mediante `CoordenadaInvalidaException`.

## 11. Técnica de código limpio

La técnica seleccionada es **KISS (Keep It Simple, Stupid)**: cada clase tiene una responsabilidad acotada y el flujo del juego utiliza operaciones explícitas. Como apoyo se evita repetir reglas en distintos componentes y se centraliza el acceso al tablero y a la persistencia.

## 12. Git y GitHub

El proyecto incluye el código y la documentación local, pero **no incluye un repositorio remoto ni historial de commits**, porque esos elementos deben crearse desde la cuenta real del equipo. La rúbrica solicita al menos dos commits por integrante en fechas diferentes. No se deben fabricar autores, fechas ni contribuciones.

Consulta `docs/GUIA_GITHUB.md` para inicializar el repositorio, conectar el remoto, organizar el trabajo de cuatro integrantes y comprobar el historial.

## 13. Limpieza de archivos generados

En Linux o macOS:

```bash
./clean.sh
```

El comando elimina `build/` y `partidas/`. Ejecuta esta acción únicamente cuando ya no necesites las clases compiladas ni el guardado local.

## 14. Alcance de esta entrega

Esta entrega incluye el código fuente, las pruebas automatizadas, scripts de ejecución, el README y documentación técnica en Markdown/PlantUML. También se proporciona `docs/INFORME_OVERLEAF.tex` como borrador fuente editable para copiar o adaptar en Overleaf. **No se genera ningún PDF.** El equipo debe completar los nombres, los datos de portada, el enlace real de GitHub y la evidencia de commits antes de presentar el informe.
