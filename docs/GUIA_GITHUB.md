# Guía de publicación y colaboración en GitHub

## 1. Crear el repositorio remoto

Un integrante debe crear en GitHub un repositorio vacío para el proyecto. No es necesario generar un README remoto si ya se utilizará el que viene en esta carpeta.

Desde la raíz del proyecto, configurar Git (si el equipo aún no lo ha hecho):

```bash
git init
git branch -M main
git add .
git commit -m "chore: estructura inicial del proyecto"
git remote add origin https://github.com/USUARIO/REPOSITORIO.git
git push -u origin main
```

Sustituye `USUARIO/REPOSITORIO` por la dirección real. No uses el texto de ejemplo literalmente.

## 2. Trabajo del equipo de cuatro integrantes

- Acordar responsables de modelo, vista/controlador, persistencia/pruebas y documentación/integración. Los responsables pueden revisar y modificar otras áreas; la división solo sirve para organizar el trabajo.
- Cada integrante debe configurar su propia identidad de Git y trabajar con su propia cuenta.
- Cada integrante debe aportar **al menos dos commits en fechas diferentes**, tal como exige la rúbrica.
- Los mensajes deben describir cambios reales, por ejemplo `feat: implementar expansión de casillas vacías`, `test: cubrir condición de victoria` o `docs: ampliar guía de ejecución`.
- Revisar los cambios del equipo antes de integrarlos en `main`.

No se deben crear commits con autores o fechas falsos. Los commits necesarios deben ser realizados por los cuatro integrantes que efectivamente desarrollaron el proyecto.

## 3. Flujo de ramas sugerido

```bash
git checkout -b feature/nombre-del-cambio
# editar y probar
git add .
git commit -m "feat: descripción concreta del cambio"
git push -u origin feature/nombre-del-cambio
```

Después, abrir un Pull Request hacia `main`, revisar y fusionar. Antes de integrar, ejecutar `mvn test`.

## 4. Verificar la participación

Ver todos los commits con autores y fechas:

```bash
git log --date=short --pretty=format:"%h | %an | %ad | %s" --all
```

Contar commits por autor:

```bash
git shortlog -sne --all
```

Para verificar la condición de dos fechas distintas, revisar el historial de cada integrante y comprobar que sus commits aparecen en al menos dos fechas calendario diferentes. La rúbrica también puede requerir que se muestre el enlace del repositorio en el informe final.

## 5. Antes de entregar

1. Ejecutar `mvn test`.
2. Ejecutar el juego desde `Main.java` en Eclipse y comprobar que inicia correctamente.
3. Verificar que la carga recupera el estado de una partida guardada.
4. Confirmar que el README coincide con la versión final.
5. Revisar que el repositorio sea accesible para el docente.
6. Copiar el enlace real de GitHub para incluirlo en el informe académico.
