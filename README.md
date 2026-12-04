# Buscaminas en consola — Programación Orientada a Objetos

**Universidad Politécnica Salesiana**  
**Asignatura:** Programación Orientada a Objetos (POO)  
**Lenguaje:** Java 17  
**Pruebas:** JUnit 5  
**Entorno recomendado:** Eclipse IDE con integración Maven (m2e)  
**Arquitectura:** Modelo–Vista–Controlador (MVC)

## 1. Descripción

Este proyecto implementa el juego Buscaminas en consola solicitado para el examen práctico de Programación Orientada a Objetos. El tablero predeterminado tiene **10 filas, 10 columnas y 10 minas** ubicadas aleatoriamente. El jugador gana al descubrir todas las casillas que no contienen minas y pierde al descubrir una mina.

El programa separa el dominio, la presentación, el control y la persistencia en paquetes independientes. La suite automatizada utiliza JUnit Jupiter 5 y está preparada para ejecutarse desde Eclipse.

## 2. Funcionalidades

- Tablero de 10 × 10 con exactamente 10 minas aleatorias.
- Cálculo de minas en las ocho posiciones adyacentes, incluidas las diagonales.
- Selección de casillas mediante coordenadas como `A5` y `J10`.
- Expansión automática de las casillas seguras contiguas al descubrir una casilla sin minas alrededor.
- Colocación y retirada de banderas.
- Detección de victoria y derrota.
- Actualización del tablero después de cada acción.
- Guardado y recuperación del estado de una partida mediante serialización binaria.
- Pruebas unitarias JUnit 5.

### Símbolos del tablero

| Símbolo | Significado |
|---|---|
| `#` | Casilla cubierta |
| `F` | Casilla marcada con una bandera |
| `X` | Mina descubierta |
| `V` | Casilla segura descubierta con cero minas adyacentes |
| `1` a `8` | Cantidad de minas en las casillas vecinas |

## 3. Requisitos

- JDK 17 o superior.
- Eclipse IDE for Java Developers con integración Maven (m2e).
- Conexión a Internet durante la primera resolución de dependencias Maven, salvo que JUnit 5 y los complementos ya estén disponibles en la caché local.

El proyecto utiliza características del lenguaje Java 17. En Eclipse, configura un JDK 17 o superior y conserva el nivel de compilación 17 establecido en `pom.xml` y en `.settings/org.eclipse.jdt.core.prefs`.

## 4. Importar el proyecto en Eclipse (Windows)

El proyecto incluye `pom.xml`, `.project`, `.classpath` y la configuración del compilador para que Eclipse identifique las carpetas de código y las dependencias de Maven.

1. Descomprime `Buscaminas_UPS_completo.zip`.
2. Abre Eclipse y selecciona **File → Import… → Maven → Existing Maven Projects**.
3. En **Root Directory**, selecciona la carpeta `minesweeper`, donde está `pom.xml`.
4. Comprueba que aparece el proyecto `com.ups:buscaminas-ups` y pulsa **Finish**.
5. Espera a que Maven resuelva las dependencias. La primera importación requiere acceso a Internet para obtener JUnit 5 y los complementos de compilación, si aún no están descargados.
6. Cuando termine la importación, expande el proyecto y verifica que no haya errores en `src/main/java` ni `src/test/java`.

Si Eclipse muestra errores de dependencias, haz clic derecho sobre el proyecto y selecciona **Maven → Update Project…**. Comprueba también en **Project → Properties → Java Compiler** que el nivel sea 17 y en **Java Build Path → Libraries** que se use un JDK 17 o superior.

## 5. Ejecutar el juego desde Eclipse

1. En el explorador de proyectos, abre `src/main/java/com/ups/buscaminas/Main.java`.
2. Haz clic derecho dentro del archivo o sobre `Main.java`.
3. Selecciona **Run As → Java Application**.
4. Utiliza la consola de Eclipse para introducir el nombre y las opciones del juego.

El menú principal presenta las opciones de nueva partida, cargar una partida guardada y salir. Durante la partida se puede descubrir una casilla, marcar o retirar una bandera, guardar o regresar al menú principal.

## 6. Ejecutar las pruebas JUnit 5 desde Eclipse

La clase de pruebas está ubicada en:

```text
src/test/java/com/ups/buscaminas/PruebasUnitariasTest.java
```

Para ejecutar la suite:

1. Expande `src/test/java` y abre `PruebasUnitariasTest.java`.
2. Haz clic derecho sobre el archivo.
3. Selecciona **Run As → JUnit Test**.
4. Revisa la vista **JUnit**. La barra verde indica que todas las pruebas finalizaron correctamente; una barra roja permite localizar el método y la aserción que fallaron.

También se puede hacer clic derecho sobre el proyecto y seleccionar **Run As → JUnit Test** para ejecutar las pruebas descubiertas en el proyecto.

La dependencia `junit-jupiter` está declarada en `pom.xml` con alcance `test`, y Maven Surefire está configurado para ejecutar JUnit Platform. La clase termina en `Test`, por lo que se ajusta al patrón de descubrimiento predeterminado de Surefire. Eclipse debe haber terminado de resolver las dependencias Maven para habilitar el ejecutor JUnit.

## 7. Cómo jugar

Al iniciar se muestra el menú principal:

```text
MENÚ PRINCIPAL
1. Nueva partida
2. Cargar partida guardada
3. Salir
```

Al comenzar una partida nueva se solicita el nombre del jugador. Durante el juego se presenta el siguiente menú:

```text
1. Descubrir una casilla
2. Marcar / retirar una bandera
3. Guardar partida
4. Volver al menú principal
```

Para descubrir o marcar una casilla, introduce su coordenada. Las letras identifican las filas (A–J) y los números las columnas (1–10). Una casilla marcada no puede descubrirse hasta retirar la bandera. Si se descubre una mina, la partida termina. Si se descubren las 90 casillas seguras, el jugador gana.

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

La distribución real de las minas y los números dependen de la generación aleatoria.

## 8. Guardado y carga de partidas

La opción **Guardar partida** escribe el estado actual en el archivo `partidas/partida-guardada.dat`. Al guardar por primera vez, el programa crea automáticamente la carpeta `partidas`. Desde el menú principal se puede seleccionar **Cargar partida guardada** para continuar.

La persistencia se implementa mediante `ObjectOutputStream` y `ObjectInputStream`. El guardado se escribe primero en un archivo temporal y después se mueve al destino para reducir el riesgo de dejar un archivo incompleto. La carga aplica un filtro de deserialización que limita el tamaño, la profundidad, el número de referencias y las clases permitidas.

El archivo `.dat` es binario y no debe editarse manualmente. No se deben cargar archivos de partidas provenientes de fuentes desconocidas.

## 9. Pruebas unitarias y TDD

La suite actual contiene **siete métodos de prueba JUnit 5** y **212 aserciones**. Los escenarios cubiertos son:

1. Conversión y validación de coordenadas.
2. Inicialización del tablero, cantidad de minas y cálculo de números adyacentes.
3. Colocación y retirada de banderas, y excepciones de casillas.
4. Expansión automática de regiones seguras.
5. Condiciones de victoria y derrota.
6. Guardado y recuperación binaria de una partida.
7. Manejo de una entrada no numérica en el menú mediante `InputMismatchException`.

También se comprueba el control de índices fuera del tablero mediante `ArrayIndexOutOfBoundsException`, que se transforma en `CoordenadaInvalidaException`, y el uso de excepciones de dominio como `CasillaYaDescubiertaException`.

La clase de pruebas utiliza `@Test`, `@DisplayName` y aserciones de `org.junit.jupiter.api.Assertions`. Para aplicar y demostrar TDD durante el desarrollo, el equipo debe conservar el orden real de cada ciclo **Rojo–Verde–Refactor** en sus commits: primero prueba fallida, luego implementación y finalmente refactorización. La suite por sí sola verifica el comportamiento, pero el historial de Git es el que permite demostrar el orden temporal del proceso.

## 10. Arquitectura y estructura del código

El sistema aplica MVC y organiza las clases por responsabilidad:

- **Modelo (`modelo`):** contiene el tablero, las casillas, el jugador, las coordenadas y las reglas de la partida.
- **Vista (`vista`):** presenta los menús, muestra el tablero y lee las entradas de consola.
- **Controlador (`controlador`):** coordina las opciones del jugador con el modelo, la vista y la persistencia.
- **Persistencia (`persistencia`):** define el contrato `RepositorioPartidas` y su implementación binaria `RepositorioPartidasBinario`.
- **Excepciones (`excepciones`):** agrupa las excepciones específicas del dominio.

### Estructura del proyecto

```text
minesweeper/
├── .classpath
├── .project
├── .settings/
│   ├── org.eclipse.jdt.core.prefs
│   └── org.eclipse.m2e.core.prefs
├── pom.xml
├── README.md
├── docs/
│   ├── DIAGRAMA_CLASES.puml
│   ├── DISENO_Y_REQUISITOS.md
│   ├── GUIA_ECLIPSE_WINDOWS.md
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
        └── PruebasUnitariasTest.java
```

## 11. Conceptos de POO aplicados

| Concepto | Aplicación |
|---|---|
| Clases y objetos | `Partida`, `Tablero`, `Jugador`, `Casilla` y sus objetos. |
| Encapsulamiento | Atributos privados; el estado de las casillas cambia mediante operaciones del modelo. |
| Herencia | `CasillaMinada` y `CasillaSegura` heredan de `Casilla`. |
| Polimorfismo | El tablero trabaja con referencias `Casilla` y utiliza los métodos abstractos de sus subclases. |
| Interfaces | `RepositorioPartidas` define el contrato de persistencia. |
| Asociación | `Partida` contiene un `Jugador` y un `Tablero`; `Tablero` administra `Casilla[][]`. |
| MVC | Los paquetes `modelo`, `vista` y `controlador` separan la lógica, la presentación y la coordinación. |

El diagrama de clases editable se encuentra en `docs/DIAGRAMA_CLASES.puml`.

## 12. Manejo de excepciones

El proyecto incluye:

- `CoordenadaInvalidaException`: coordenadas con formato incorrecto o fuera de los límites.
- `CasillaYaDescubiertaException`: intento de descubrir o marcar una casilla ya descubierta.
- `CasillaMarcadaException`: intento de descubrir una casilla que tiene bandera.
- `PartidaTerminadaException`: intento de actuar después de ganar o perder.

La vista captura `InputMismatchException` cuando se introduce una opción no numérica. El tablero captura `ArrayIndexOutOfBoundsException` al acceder a una posición inexistente y comunica el problema mediante una excepción de dominio.

## 13. Técnica de código limpio

La técnica seleccionada es **KISS (Keep It Simple)**. Las clases tienen responsabilidades acotadas, los nombres representan conceptos del dominio y las reglas del juego se concentran en el modelo. La vista no implementa las reglas ni realiza operaciones de persistencia.

## 14. GitHub y participación del equipo

El proyecto incluye `docs/GUIA_GITHUB.md` con una propuesta de organización del trabajo y publicación. El equipo debe crear su repositorio remoto real y compartir su enlace en el informe académico.

La rúbrica solicita cuatro integrantes y al menos dos commits por integrante en fechas diferentes. Cada estudiante debe trabajar con su propia identidad de Git y registrar cambios reales. El ZIP no inventa autores, fechas ni un repositorio remoto.

## 15. Documentación incluida

- `README.md`: requisitos, importación en Eclipse, ejecución, uso y pruebas.
- `docs/DIAGRAMA_CLASES.puml`: diagrama de clases en formato PlantUML.
- `docs/DISENO_Y_REQUISITOS.md`: decisiones de diseño y trazabilidad respecto del enunciado.
- `docs/GUIA_ECLIPSE_WINDOWS.md`: instrucciones para el entorno Windows del docente.
- `docs/GUIA_GITHUB.md`: organización del repositorio y colaboración de los cuatro integrantes.
- `docs/GUIA_TDD.md`: ciclo Rojo–Verde–Refactor y alcance de las pruebas.

El proyecto no incluye scripts de ejecución ni archivos de informe LaTeX/PDF. El informe académico se elaborará por separado.
