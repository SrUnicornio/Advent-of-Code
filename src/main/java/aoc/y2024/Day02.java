/**
 * Universidad de La Laguna
 * Escuela Superior de Ingeniería y Tecnología
 * Grado en Ingeniería Informática
 * Práctica personal de Java: Advent of Code 2024
 *
 * @file Day02.java
 * @author Álvaro Pérez Ramos - alu0101574042@ull.edu.es
 * @date 30/11/2026
 * @brief Día 2: Red-Nosed Reports. Solución de las dos partes.
 * @see https://adventofcode.com/2024/day/2
 */

package aoc.y2024;

import aoc.common.Solution;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Solución del día 2 de Advent of Code 2024: Red-Nosed Reports.
 */
public class Day02 implements Solution {

  /** Diferencia mínima permitida entre dos niveles seguidos. */
  private static final int MIN_STEP = 1;
  /** Diferencia máxima permitida entre dos niveles seguidos. */
  private static final int MAX_STEP = 3;

  /**
   * Cuenta los informes seguros.
   *
   * @param input una línea por informe, niveles separados por espacios
   * @return el número de informes seguros
   */
  @Override
  public Object partOne(String input) {
    return parseReports(input).stream()
        .filter(Day02::isSafe)
        .count();
  }

  /**
   * Cuenta los informes seguros admitiendo que se quite un único nivel.
   *
   * @param input una línea por informe, niveles separados por espacios
   * @return el número de informes seguros con como mucho una eliminación
   */
  @Override
  public Object partTwo(String input) {
    return parseReports(input).stream()
        .filter(Day02::isSafeWithOneRemoval)
        .count();
  }

  /**
   * Convierte el input en una lista de informes, cada uno con sus niveles.
   *
   * @param input una línea por informe, niveles separados por espacios
   * @return los informes
   */
  private static List<List<Integer>> parseReports(String input) {
    List<List<Integer>> reports = new ArrayList<>();
    for (String line : input.lines().toList()) {
      List<Integer> report = Arrays.stream(line.strip().split("\\s+"))
          .map(Integer::parseInt)
          .toList();
      reports.add(report);
    }
    return reports;
  }

  /**
   * Indica si un informe es seguro: todo creciente o todo decreciente,
   * y cada paso entre MIN_STEP y MAX_STEP.
   *
   * @param report niveles del informe
   * @return true si es seguro
   */
  private static boolean isSafe(List<Integer> report) {
    if (report.size() < 2) {
      return true;
    }
    int direction = Integer.signum(report.get(1) - report.get(0));
    for (int i = 0; i < report.size() - 1; i++) {
      int step = direction * (report.get(i + 1) - report.get(i));
      if (step < MIN_STEP || step > MAX_STEP) {
        return false;
      }
    }
    return true;
  }

  /**
   * Indica si un informe es seguro tal cual o quitando un único nivel.
   *
   * @param report niveles del informe
   * @return true si es seguro con como mucho una eliminación
   */
  private static boolean isSafeWithOneRemoval(List<Integer> report) {
    if (isSafe(report)) {
      return true;
    }
    for (int i = 0; i < report.size(); i++) {
      List<Integer> withoutOneLevel = new ArrayList<>(report);
      withoutOneLevel.remove(i);
      if (isSafe(withoutOneLevel)) {
        return true;
      }
    }
    return false;
  }
}