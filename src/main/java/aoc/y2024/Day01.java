/**
 * Universidad de La Laguna
 * Escuela Superior de Ingeniería y Tecnología
 * Grado en Ingeniería Informática
 * Práctica personal de Java: Advent of Code 2024
 *
 * @file Day01.java
 * @author Álvaro Pérez Ramos - alu0101574042@ull.edu.es
 * @date 30/11/2026
 * @brief Día 1: Historian Hysteria. Solución de las dos partes.
 * @see https://adventofcode.com/2024/day/1
 */

package aoc.y2024;

import aoc.common.Solution;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Solución del día 1 de Advent of Code 2024: Historian Hysteria.
 */
public class Day01 implements Solution {

  /**
   * Las dos columnas del input, ya convertidas a números.
   *
   * @param left  columna izquierda
   * @param right columna derecha
   */
  private record Columns(List<Integer> left, List<Integer> right) {
  }

  /**
   * Suma las distancias entre las dos columnas emparejando sus números de menor a
   * mayor.
   *
   * @param input texto con dos números por línea
   * @return la distancia total entre las dos columnas
   */
  @Override
  public Object partOne(String input) {
    Columns columns = parseColumns(input);
    List<Integer> left = new ArrayList<>(columns.left());
    List<Integer> right = new ArrayList<>(columns.right());
    left.sort(Comparator.naturalOrder());
    right.sort(Comparator.naturalOrder());
    long totalDistance = 0;
    for (int i = 0; i < left.size(); i++) {
      totalDistance += Math.abs((long) left.get(i) - right.get(i));
    }
    return totalDistance;
  }

  /**
   * Calcula la puntuación de similitud: cada número de la izquierda multiplicado
   * por las
   * veces que aparece en la columna derecha.
   *
   * @param input texto con dos números por línea
   * @return la puntuación de similitud total
   */
  @Override
  public Object partTwo(String input) {
    Columns columns = parseColumns(input);
    Map<Integer, Long> rightCounts = countOccurrences(columns.right());
    long similarity = 0;
    for (int number : columns.left()) {
      similarity += number * rightCounts.getOrDefault(number, 0L);
    }
    return similarity;
  }

  /**
   * Convierte el input en las dos columnas de números.
   *
   * @param input texto con dos números por línea separados por espacios
   * @return las dos columnas
   * @throws IllegalArgumentException si alguna línea no tiene exactamente dos
   *                                  números
   */
  private static Columns parseColumns(String input) {
    List<Integer> left = new ArrayList<>();
    List<Integer> right = new ArrayList<>();
    for (String line : input.lines().toList()) {
      String[] parts = line.strip().split("\\s+");
      if (parts.length != 2) {
        throw new IllegalArgumentException("Línea mal formada: \"" + line + "\"");
      }
      left.add(Integer.parseInt(parts[0]));
      right.add(Integer.parseInt(parts[1]));
    }
    return new Columns(left, right);
  }

  /**
   * Cuenta cuántas veces aparece cada número de una lista.
   *
   * @param numbers lista de números
   * @return un mapa de número a número de apariciones
   */
  private static Map<Integer, Long> countOccurrences(List<Integer> numbers) {
    return numbers.stream()
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
  }
}