/**
 * Universidad de La Laguna
 * Escuela Superior de Ingeniería y Tecnología
 * Grado en Ingeniería Informática
 * Práctica personal de Java: Advent of Code 2024
 *
 * @file Day08Test.java
 * @author Álvaro Pérez Ramos - alu0101574042@ull.edu.es
 * @date 30/11/2026
 * @brief Día 8: Resonant Collinearity. Tests con el ejemplo del enunciado.
 * @see https://adventofcode.com/2024/day/8
 */

package aoc.y2024;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import aoc.common.InputLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Tests del día 8 de 2024 con el ejemplo del enunciado.
 *
 * <p>El ejemplo se lee de {@code inputs/2024/day08-example.txt}, que git ignora, para
 * no publicar texto de Advent of Code. Si el fichero no existe, los tests se saltan.
 * Pon las respuestas esperadas del enunciado y quita el {@code @Disabled}.</p>
 */
class Day08Test {

  private final Day08 solution = new Day08();

  /**
   * Lee el ejemplo del enunciado o salta el test si todavía no lo has guardado.
   *
   * @return el texto del ejemplo
   */
  private static String example() {
    Path examplePath = InputLoader.examplePathOf(2024, 8);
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
