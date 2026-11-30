package aoc.common;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Carga los inputs personales desde la carpeta {@code inputs/} de la raíz del proyecto.
 *
 * <p>El input de un día se guarda en {@code inputs/<AÑO>/day<NN>.txt} y el ejemplo del
 * enunciado en {@code inputs/<AÑO>/day<NN>-example.txt}. Esa carpeta está en el
 * {@code .gitignore}: Advent of Code pide no publicar ni los inputs ni el texto de los
 * enunciados.</p>
 */
public final class InputLoader {

  /** Carpeta raíz donde se guardan los inputs. */
  private static final Path INPUTS_DIRECTORY = Path.of("inputs");

  private InputLoader() {
    // Clase de utilidad: no se instancia
  }

  /**
   * Devuelve la ruta del input de un día.
   *
   * @param year año del evento (por ejemplo, 2024)
   * @param day día del calendario, de 1 a 25
   * @return la ruta {@code inputs/<AÑO>/day<NN>.txt}
   */
  public static Path pathOf(int year, int day) {
    return INPUTS_DIRECTORY.resolve(String.valueOf(year)).resolve("day%02d.txt".formatted(day));
  }

  /**
   * Devuelve la ruta del ejemplo del enunciado de un día.
   *
   * @param year año del evento
   * @param day día del calendario, de 1 a 25
   * @return la ruta {@code inputs/<AÑO>/day<NN>-example.txt}
   */
  public static Path examplePathOf(int year, int day) {
    return INPUTS_DIRECTORY.resolve(String.valueOf(year)).resolve("day%02d-example.txt".formatted(day));
  }

  /**
   * Lee el input completo de un día.
   *
   * @param year año del evento
   * @param day día del calendario, de 1 a 25
   * @return el contenido del fichero, sin el salto de línea final
   * @throws IllegalStateException si el fichero no existe
   * @throws UncheckedIOException si el fichero no se puede leer
   */
  public static String load(int year, int day) {
    Path inputPath = pathOf(year, day);
    if (!Files.exists(inputPath)) {
      throw new IllegalStateException(
          "No existe " + inputPath + ". Descarga tu input de https://adventofcode.com/"
              + year + "/day/" + day + "/input y guárdalo en esa ruta.");
    }
    return read(inputPath);
  }

  /**
   * Lee un fichero de texto completo.
   *
   * @param inputPath ruta del fichero
   * @return el contenido del fichero, sin el salto de línea final
   * @throws UncheckedIOException si el fichero no se puede leer
   */
  public static String read(Path inputPath) {
    try {
      return Files.readString(inputPath).stripTrailing();
    } catch (IOException exception) {
      throw new UncheckedIOException("No se pudo leer " + inputPath, exception);
    }
  }
}
