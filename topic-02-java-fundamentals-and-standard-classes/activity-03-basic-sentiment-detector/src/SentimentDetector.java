import java.util.Scanner;

/**
 * <h2>Actividad 2.6.3 — Detector básico de sentimiento</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico | <b>Tiempo estimado:</b>
 * 25 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> En Procesamiento de Lenguaje Natural (NLP), el primer
 * paso es
 * limpiar y dividir texto (<i>tokenización</i>) para detectar señales simples.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Define dos arreglos de palabras clave:
 * 
 * <pre>{@code
 * String[] positivas = { "bueno", "excelente", "genial", "rapido", "util" };
 * String[] negativas = { "malo", "lento", "error", "pesimo", "dificil" };
 * }</pre>
 * 
 * </li>
 * <li>Pide al usuario que escriba una reseña corta con
 * {@code Scanner.nextLine()}.</li>
 * <li>Limpia el texto encadenando métodos de {@code String}:
 * <ul>
 * <li>Elimina espacios extremos ({@code trim()}).</li>
 * <li>Convierte a minúsculas ({@code toLowerCase()}).</li>
 * <li>Quita signos básicos como {@code ,}, {@code .}, {@code !}, {@code ?} con
 * {@code replace(...)}.</li>
 * <li>Separa las palabras con {@code split("\\s+")}.</li>
 * </ul>
 * </li>
 * <li>Recorre las palabras con un bucle {@code for} y cuenta cuántas coinciden
 * con
 * {@code positivas} y cuántas con {@code negativas}.</li>
 * <li>Muestra el conteo y clasifica la reseña como {@code Positivo},
 * {@code Negativo} o {@code Neutral}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class SentimentDetector {

    public static void main(String[] args) {
        final String[] positivas = { "bueno", "excelente", "genial", "rapido", "util" };
        final String[] negativas = { "malo", "lento", "error", "pesimo", "dificil" };

        Scanner sc = new Scanner(System.in);
        // se puede usar expresiones regulares para quitar los signos de puntuacion, al
        // lo cual hace referecia `\\p{Punct}.
        // Pero aqui se observa un problema si alguie escribe "¡Excelente!", el token
        // queda "¡excelente"
        // Entonces usamos .replaceAll("[\\p{Punct}¡¿]", "")
        String cleaned;
        do {
            System.out.print("Escribe una reseña: ");
            cleaned = sc.nextLine().toLowerCase().replaceAll("[\\p{Punct}¡¿]", "").trim();
        } while (cleaned.isBlank());

        String[] message = cleaned.split("\\s+");

        int pos = 0;
        int neg = 0;

        for (String word : message) {
            for (String posWord : positivas) {
                if (word.equals(posWord)) {
                    pos++;
                }
            }
            for (String negWord : negativas) {
                if (word.equals(negWord)) {
                    neg++;
                }
            }
        }

        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);

        if (pos > neg) {
            System.out.println("Positivo");
        } else if (neg > pos) {
            System.out.println("Negativo");
        } else {
            System.out.println("Neutral");
        }
        sc.close();
    }

}
