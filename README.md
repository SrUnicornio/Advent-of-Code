# Advent of Code en Java

**Álvaro Pérez Ramos** · Soluciones de [Advent of Code](https://adventofcode.com) en **Java 21**, con Maven y JUnit 5.

Empiezo por 2024, que ya resolví en C++, para centrarme en escribir Java idiomático: colecciones, `Stream`, `record`, `switch` como expresión y tests con JUnit. El proyecto admite cualquier año.

## Requisitos

- JDK 21
- Maven 3.6.3 o superior

## Estructura

```
src/main/java/aoc/
├── Main.java              Ejecuta un día con tu input
├── common/
│   ├── Solution.java      Interfaz que implementa cada día (partOne / partTwo)
│   └── InputLoader.java   Lee los ficheros de inputs/
└── y2024/
    └── Day01.java …       Una clase por día
src/test/java/aoc/y2024/
    └── Day01Test.java …   Tests con el ejemplo del enunciado
scripts/nuevo-dia.sh       Crea la clase y el test de un día nuevo
inputs/                    Inputs y ejemplos (ignorada por git)
```

## Uso

**Crear un día** (cualquier año):

```bash
scripts/nuevo-dia.sh 2024 13 "Claw Contraption"
```

Crea `aoc/y2024/Day13.java` y su test con la cabecera de las prácticas, y la carpeta `inputs/2024/`. El título es opcional. No sobrescribe nada que ya exista.

**Guardar el input y el ejemplo:**

```
inputs/2024/day13.txt           Tu input personal (adventofcode.com/2024/day/13/input)
inputs/2024/day13-example.txt   El ejemplo pequeño del enunciado
```

**Ejecutar un día** con tu input:

```bash
mvn -q compile exec:java -Dexec.args="2024 13"
```

**Pasar los tests** con los ejemplos:

```bash
mvn test
```

Cada test empieza desactivado con `@Disabled`. Cuando pongas la respuesta esperada del ejemplo, quita esa anotación. Si el fichero del ejemplo no existe, el test se salta en vez de fallar.

## Inputs y enunciados

Advent of Code pide no publicar el texto de los puzzles ni los inputs personales. Por eso tanto los inputs como los ejemplos van en `inputs/`, que está en el `.gitignore`. En el repositorio solo está el código de las soluciones.

## Progreso

| Año | Días |
|---|---|
| 2024 | 1–12 preparados |
