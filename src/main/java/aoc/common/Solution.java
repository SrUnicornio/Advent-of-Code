package aoc.common;

/**
 * Solución de un día de Advent of Code.
 *
 * <p>Cada día se implementa en una clase {@code aoc.y<AÑO>.Day<NN>} (por ejemplo
 * {@code aoc.y2024.Day01}) que implementa esta interfaz. Las dos partes reciben el input
 * completo como texto y devuelven la respuesta; el tipo de la respuesta es libre
 * ({@code int}, {@code long}, {@code String}...) y se muestra con {@code toString()}.</p>
 */
public interface Solution {

  /**
   * Resuelve la primera parte del día.
   *
   * @param input contenido completo del fichero de entrada
   * @return la respuesta de la primera parte
   */
  Object partOne(String input);

  /**
   * Resuelve la segunda parte del día.
   *
   * @param input contenido completo del fichero de entrada
   * @return la respuesta de la segunda parte
   */
  Object partTwo(String input);
}
