import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * <h2>Actividad 4.6.3 — Frecuencias <i>Bag of Words</i> ({@code HashMap})</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo
 * estimado:</b> 30 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtema 4.3.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Lee un párrafo por consola, normalízalo (minúsculas y sin puntuación
 * básica)
 * y sepáralo en palabras.</li>
 * <li>Construye un {@code HashMap<String, Integer>} usando
 * {@code getOrDefault(palabra, 0) + 1}.</li>
 * <li>Elimina <i>stop words</i> ({@code "el"}, {@code "la"}, {@code "de"},
 * {@code "y"},
 * {@code "en"}, {@code "a"}) del mapa.</li>
 * <li>Permite consultar la frecuencia de una palabra y muestra las <b>3
 * palabras más frecuentes</b>.</li>
 * </ol>
 *
 * @since Java 21
 */
public class BagOfWordsAnalyzer {

    private static final Set<String> STOP_WORDS = Set.of("el", "la", "de", "y", "en", "a");

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingresa un párrafo: ");
            if (!sc.hasNextLine()) {
                System.out.println("No se ingresó texto.");
                return;
            }

            String texto = sc.nextLine()
                    .toLowerCase(Locale.ROOT)
                    .replaceAll("[^\\p{L}\\p{Nd}\\s]", " ")
                    .trim();

            HashMap<String, Integer> mapa = new HashMap<>();

            if (!texto.isEmpty()) {
                String[] palabras = texto.split("\\s+");
                for (String palabra : palabras) {
                    mapa.put(palabra, mapa.getOrDefault(palabra, 0) + 1);
                }
            }

            // Eliminar stop words directamente del HashMap
            mapa.keySet().removeAll(STOP_WORDS);

            if (mapa.isEmpty()) {
                System.out.println("No quedaron palabras relevantes tras filtrar las stop words.");
                return;
            }

            System.out.println("\nTop 3 de palabras más frecuentes:");
            mapa.entrySet()
                    .stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                            .thenComparing(Map.Entry.comparingByKey()))
                    .limit(3)
                    .forEach(e -> System.out.println("- " + e.getKey() + ": " + e.getValue()));

            System.out.print("\nIngresa una palabra para consultar su frecuencia: ");
            if (sc.hasNextLine()) {
                String consulta = sc.nextLine()
                        .toLowerCase(Locale.ROOT)
                        .replaceAll("[^\\p{L}\\p{Nd}]", "")
                        .trim();
                int frecuencia = mapa.getOrDefault(consulta, 0);
                System.out.println("Frecuencia de \"" + consulta + "\": " + frecuencia);
            }
        }
    }
}
