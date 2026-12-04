# Guía rápida: Eclipse en Windows

## Requisitos

- Eclipse IDE for Java Developers con integración Maven (m2e).
- JDK 17 o superior configurado en Eclipse.
- Conexión a Internet durante la primera resolución de dependencias Maven, salvo que ya estén descargadas.

## Importar el proyecto

1. Descomprimir el ZIP.
2. En Eclipse, abrir **File → Import… → Maven → Existing Maven Projects**.
3. Seleccionar como raíz la carpeta `minesweeper`, donde está `pom.xml`.
4. Confirmar el proyecto `com.ups:buscaminas-ups` y pulsar **Finish**.
5. Esperar a que Maven termine de resolver JUnit 5.
6. Si aparecen errores de dependencias, hacer clic derecho en el proyecto y seleccionar **Maven → Update Project…**.

## Ejecutar el juego

Abrir `src/main/java/com/ups/buscaminas/Main.java`, hacer clic derecho y seleccionar **Run As → Java Application**.

## Ejecutar las pruebas

Abrir `src/test/java/com/ups/buscaminas/PruebasUnitariasTest.java`, hacer clic derecho y seleccionar **Run As → JUnit Test**. También se puede hacer clic derecho en el proyecto y ejecutar **Run As → JUnit Test** para ejecutar la suite completa.

La vista **JUnit** debe mostrar siete pruebas. Una barra verde indica que todas terminaron correctamente; una barra roja permite abrir el método y la aserción que falló.

## Ejecutar desde PowerShell

Desde la raíz del proyecto:

```powershell
mvn clean test
```

Este comando compila el proyecto con Java 17 y ejecuta JUnit 5 mediante Maven Surefire.
