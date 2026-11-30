/**
 * Universidad de La Laguna
 * Escuela Superior de Ingeniería y Tecnología
 * Grado en Ingeniería Informática
 * Práctica personal de Java: Advent of Code 2024
 *
 * @file Day03.java
 * @author Álvaro Pérez Ramos - alu0101574042@ull.edu.es
 * @date 30/11/2026
 * @brief Día 3: Mull It Over. Solución de las dos partes.
 * @see https://adventofcode.com/2024/day/3
 */

package aoc.y2024;

import aoc.common.Solution;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Solución del día 3 de Advent of Code 2024: Mull It Over.
 */
public class Day03 implements Solution {

  /**
   * Instrucción de multiplicación válida, con los dos factores como grupos 1 y 2.
   */
  private static final Pattern MULTIPLICATION = Pattern.compile("mul\\((\\d{1,3}),(\\d{1,3})\\)");

  /** Multiplicación, do() o don't(): las tres instrucciones de la parte 2. */
  private static final Pattern INSTRUCTION = Pattern.compile("mul\\((\\d{1,3}),(\\d{1,3})\\)|do\\(\\)|don't\\(\\)");

  /**
   * Suma los productos de todas las multiplicaciones válidas.
   *
   * @param input memoria corrupta con instrucciones mezcladas
   * @return la suma de los productos
   */
  @Override
  public Object partOne(String input) {
    return MULTIPLICATION.matcher(input).results()
        .mapToLong(Day03::multiply)
        .sum();
  }

  /**
   * Suma los productos de las multiplicaciones activas: un do() las activa y un
   * don't() las desactiva hasta el siguiente do().
   *
   * @param input memoria corrupta con instrucciones mezcladas
   * @return la suma de los productos activos
   */
  @Override
  public Object partTwo(String input) {
    Matcher matcher = INSTRUCTION.matcher(input);
    boolean active = true;
    long total = 0;
    while (matcher.find()) {
      String instruction = matcher.group();
      if (instruction.equals("do()")) {
        active = true;
      } else if (instruction.equals("don't()")) {
        active = false;
      } else if (active) {
        total += multiply(matcher);
      }
    }
    return total;
  }

  /**
   * Multiplica los dos factores de una instrucción de multiplicación.
   *
   * @param multiplication coincidencia de una multiplicación, con los factores en
   *                       los grupos 1 y 2
   * @return el producto de los dos factores
   */
  private static long multiply(MatchResult multiplication) {
    return (long) Integer.parseInt(multiplication.group(1)) * Integer.parseInt(multiplication.group(2));
  }
}