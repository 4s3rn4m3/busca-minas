# Guía de pruebas y TDD

## Objetivo

La suite `PruebasUnitariasTest` utiliza JUnit 5 para verificar reglas del juego y situaciones de entrada sin depender de una partida interactiva. Las semillas fijas del generador aleatorio hacen reproducibles los escenarios.

## Ciclo Rojo–Verde–Refactor

Para aplicar y evidenciar TDD durante el desarrollo de cada comportamiento:

1. **Rojo:** escribir una prueba que describa el comportamiento esperado y comprobar que falla por la razón correcta.
2. **Verde:** implementar el mínimo código necesario para que la prueba pase.
3. **Refactor:** mejorar nombres, estructura o duplicación manteniendo las pruebas en verde.
4. Registrar las etapas mediante commits sucesivos y reales. No se deben alterar fechas ni autores para aparentar un orden que no ocurrió.

## Casos cubiertos

| Grupo | Comprobaciones |
|---|---|
| Coordenadas | `A5`, `J10`, letras fuera del tablero y columnas fuera del tablero. |
| Inicialización | 10 minas, 90 casillas seguras, dimensiones de prueba y números adyacentes. |
| Banderas | Colocar, retirar, impedir descubrir una marcada e impedir marcar una descubierta. |
| Expansión | Descubrir una casilla cero, abrir la región segura y no revelar minas. |
| Estado de partida | Victoria al descubrir todas las seguras y derrota al descubrir una mina. |
| Persistencia | Guardar y recuperar nombre, configuración y estado de una bandera. |
| Entrada de consola | Capturar una opción no numérica mediante `InputMismatchException`. |

La suite contiene siete métodos anotados con `@Test` y 212 aserciones ejecutadas por JUnit Jupiter.

## Ejecutar desde Eclipse

Abre `src/test/java/com/ups/buscaminas/PruebasUnitariasTest.java`, haz clic derecho y selecciona **Run As → JUnit Test**. La vista JUnit presenta el resultado de cada método y señala las aserciones fallidas.

También se puede ejecutar la suite completa haciendo clic derecho sobre el proyecto y seleccionando **Run As → JUnit Test**.

## Alcance de TDD

La existencia de pruebas automatizadas no demuestra, por sí sola, que fueron escritas antes de la implementación. Para demostrar el proceso exigido por el examen, el equipo debe conservar en Git los commits que evidencien el orden Rojo, Verde y Refactor para los cambios que realice.
