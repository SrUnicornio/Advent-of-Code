#!/usr/bin/env bash
#
# Crea el esqueleto de un día de Advent of Code: la clase de la solución, su test
# y la carpeta para el input. No sobrescribe nada que ya exista.
#
# Uso: scripts/nuevo-dia.sh <AÑO> <DÍA> ["Título del día"]
# Ejemplo: scripts/nuevo-dia.sh 2024 1 "Historian Hysteria"
#   -> src/main/java/aoc/y2024/Day01.java
#   -> src/test/java/aoc/y2024/Day01Test.java
#   -> inputs/2024/ (aquí guardas day01.txt y day01-example.txt, que git ignora)

set -euo pipefail

if [[ $# -lt 2 || $# -gt 3 ]]; then
  echo "Uso: $0 <AÑO> <DÍA> [\"Título del día\"]" >&2
  exit 1
fi

year="$1"
day_number="$((10#$2))"
if (( day_number < 1 || day_number > 25 )); then
  echo "El día tiene que estar entre 1 y 25" >&2
  exit 1
fi
day="$(printf '%02d' "$day_number")"
title="${3:-Título del día}"
today="$(date +%d/%m/%Y)"

# Cabecera común a la solución y al test, con el estilo de las prácticas de la ULL.
# Recibe el nombre del fichero y la descripción breve.
header() {
  cat <<HEADER
/**
 * Universidad de La Laguna
 * Escuela Superior de Ingeniería y Tecnología
 * Grado en Ingeniería Informática
 * Práctica personal de Java: Advent of Code ${year}
 *
 * @file $1
 * @author Álvaro Pérez Ramos - alu0101574042@ull.edu.es
 * @date ${today}
 * @brief $2
 * @see https://adventofcode.com/${year}/day/${day_number}
 */

HEADER
}

project_root="$(cd "$(dirname "$0")/.." && pwd)"
package_path="aoc/y${year}"
solution_file="${project_root}/src/main/java/${package_path}/Day${day}.java"
test_file="${project_root}/src/test/java/${package_path}/Day${day}Test.java"

mkdir -p "$(dirname "$solution_file")" "$(dirname "$test_file")" "${project_root}/inputs/${year}"

if [[ -e "$solution_file" ]]; then
  echo "Ya existe ${solution_file#"$project_root"/}, no lo toco"
else
  header "Day${day}.java" "Día ${day_number}: ${title}. Solución de las dos partes." > "$solution_file"
  cat >> "$solution_file" <<EOF
package aoc.y${year};

import aoc.common.Solution;

/**
 * Solución del día ${day_number} de Advent of Code ${year}: ${title}.
 */
public class Day${day} implements Solution {

  @Override
  public Object partOne(String input) {
    throw new UnsupportedOperationException("Parte 1 sin resolver");
  }

  @Override
  public Object partTwo(String input) {
    throw new UnsupportedOperationException("Parte 2 sin resolver");
  }
}
EOF
  echo "Creado ${solution_file#"$project_root"/}"
fi

if [[ -e "$test_file" ]]; then
  echo "Ya existe ${test_file#"$project_root"/}, no lo toco"
else
  header "Day${day}Test.java" "Día ${day_number}: ${title}. Tests con el ejemplo del enunciado." > "$test_file"
  cat >> "$test_file" <<EOF
package aoc.y${year};

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import aoc.common.InputLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Tests del día ${day_number} de ${year} con el ejemplo del enunciado.
 *
 * <p>El ejemplo se lee de {@code inputs/${year}/day${day}-example.txt}, que git ignora, para
 * no publicar texto de Advent of Code. Si el fichero no existe, los tests se saltan.
 * Pon las respuestas esperadas del enunciado y quita el {@code @Disabled}.</p>
 */
class Day${day}Test {

  private final Day${day} solution = new Day${day}();

  /**
   * Lee el ejemplo del enunciado o salta el test si todavía no lo has guardado.
   *
   * @return el texto del ejemplo
   */
  private static String example() {
    Path examplePath = InputLoader.examplePathOf(${year}, ${day_number});
    assumeTrue(Files.exists(examplePath), "Falta " + examplePath);
    return InputLoader.read(examplePath);
  }

  @Test
  @Disabled("Falta la respuesta esperada del ejemplo")
  void partOneSolvesTheExample() {
    assertEquals("RESPUESTA_ESPERADA", solution.partOne(example()).toString());
  }

  @Test
  @Disabled("Falta la respuesta esperada del ejemplo")
  void partTwoSolvesTheExample() {
    assertEquals("RESPUESTA_ESPERADA", solution.partTwo(example()).toString());
  }
}
EOF
  echo "Creado ${test_file#"$project_root"/}"
fi

echo "Guarda tu input en inputs/${year}/day${day}.txt y el ejemplo del enunciado en inputs/${year}/day${day}-example.txt"
