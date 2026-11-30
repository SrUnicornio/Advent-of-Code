package aoc;

import aoc.common.InputLoader;
import aoc.common.Solution;
import java.util.function.Function;

/**
 * Punto de entrada: ejecuta las dos partes de un día con el input personal.
 *
 * <p>Uso: {@code mvn -q compile exec:java -Dexec.args="<AÑO> <DÍA>"}, por ejemplo
 * {@code -Dexec.args="2024 1"}. Busca la clase {@code aoc.y<AÑO>.Day<NN>}, lee
 * {@code inputs/<AÑO>/day<NN>.txt} y muestra cada respuesta con el tiempo que ha tardado.</p>
 */
public final class Main {

  private Main() {
    // Solo contiene el método main
  }

  /**
   * Ejecuta el día indicado en la línea de comandos.
   *
   * @param args año y día, por ejemplo {@code 2024 1}
   */
  public static void main(String[] args) {
    if (args.length != 2) {
      System.err.println("Uso: mvn -q compile exec:java -Dexec.args=\"<AÑO> <DÍA>\"");
      System.exit(1);
    }
    int year = Integer.parseInt(args[0]);
    int day = Integer.parseInt(args[1]);

    Solution solution = loadSolution(year, day);
    String input = InputLoader.load(year, day);

    System.out.printf("Advent of Code %d — Día %d%n", year, day);
    runPart("Parte 1", solution::partOne, input);
    runPart("Parte 2", solution::partTwo, input);
  }

  /**
   * Crea la solución de un día a partir del nombre de su clase.
   *
   * @param year año del evento
   * @param day día del calendario
   * @return una instancia de {@code aoc.y<AÑO>.Day<NN>}
   * @throws IllegalArgumentException si la clase no existe o no implementa {@link Solution}
   */
  private static Solution loadSolution(int year, int day) {
    String className = "aoc.y%d.Day%02d".formatted(year, day);
    try {
      Object instance = Class.forName(className).getDeclaredConstructor().newInstance();
      if (instance instanceof Solution solution) {
        return solution;
      }
      throw new IllegalArgumentException(className + " no implementa Solution");
    } catch (ClassNotFoundException exception) {
      throw new IllegalArgumentException(
          "No existe " + className + ". Créalo con scripts/nuevo-dia.sh " + year + " " + day,
          exception);
    } catch (ReflectiveOperationException exception) {
      throw new IllegalArgumentException("No se pudo crear " + className, exception);
    }
  }

  /**
   * Ejecuta una parte y muestra su respuesta y su tiempo, o que está sin resolver.
   *
   * @param label nombre de la parte que se muestra
   * @param part la parte que se ejecuta
   * @param input input del día
   */
  private static void runPart(String label, Function<String, Object> part, String input) {
    long start = System.nanoTime();
    try {
      Object answer = part.apply(input);
      double elapsedMilliseconds = (System.nanoTime() - start) / 1_000_000.0;
      System.out.printf("  %s: %s  (%.1f ms)%n", label, answer, elapsedMilliseconds);
    } catch (UnsupportedOperationException exception) {
      System.out.printf("  %s: sin resolver%n", label);
    }
  }
}
