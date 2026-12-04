# Guía de pruebas y TDD

## Objetivo

La suite `PruebasUnitarias` verifica reglas de dominio sin requerir una interfaz gráfica, dependencias externas ni acceso a Internet. Está construida sobre el JDK para que pueda ejecutarse en un entorno de laboratorio con Java 17 o superior.

## Ciclo Rojo–Verde–Refactor

Para evidenciar TDD al continuar el proyecto, seguir este orden para cada comportamiento nuevo:

1. **Rojo:** escribir una prueba pequeña que describa el comportamiento esperado y comprobar que falla por la razón correcta.
2. **Verde:** implementar el mínimo código necesario para que la prueba pase.
3. **Refactor:** mejorar nombres, estructura o duplicación manteniendo todas las pruebas en verde.
4. Registrar cada etapa con commits claros y sucesivos. No se deben alterar fechas ni autores para aparentar un orden que no ocurrió.

## Casos cubiertos

| Grupo | Comprobaciones |
|---|---|
| Coordenadas | `A5`, `J10`, letras fuera del tablero y columnas fuera del tablero. |
| Inicialización | 10 minas, 90 casillas seguras, dimensiones de prueba y números adyacentes. |
| Banderas | Colocar, retirar, impedir descubrir una marcada e impedir marcar una descubierta. |
| Expansión | Descubrir una casilla cero, abrir la región segura y no revelar minas. |
| Estado de partida | Victoria al descubrir todas las seguras y derrota al descubrir una mina. |
| Persistencia | Guardar y recuperar nombre, configuración y estado de una bandera. |

## Ejecutar

```bash
./test.sh
```

La salida termina con el número de comprobaciones ejecutadas si todo pasa. Si una comprobación falla, el proceso finaliza con error y muestra el caso que no se cumplió.

## Ampliaciones sugeridas

Antes de añadir una funcionalidad, definir su prueba. Algunas ampliaciones razonables son probar el rechazo de un archivo de guardado alterado, la persistencia después de varias revelaciones y entradas de consola no numéricas en el menú.
