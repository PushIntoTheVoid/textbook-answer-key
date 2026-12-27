/**
 * <h2>Actividad 2.6.4 — Normalización y similitud de perfiles</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo
 * estimado:</b> 30 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> La <i>normalización Min-Max</i> lleva datos numéricos
 * a la escala
 * {@code [0.0, 1.0]}, y la <i>distancia euclidiana</i> mide qué tan parecidos
 * son dos perfiles
 * (base de recomendadores).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li><b>Parte A — Normalización Min-Max:</b>
 * <ul>
 * <li>Declara {@code double[] notas = {45.0, 72.5, 90.0, 60.0, 81.5};} (o léelo
 * por consola).</li>
 * <li>Encuentra {@code min}, {@code max} y {@code promedio} usando
 * {@code Math.min} y {@code Math.max}.</li>
 * <li>Crea {@code double[] normalizadas} aplicando:
 * 
 * <pre>{@code
 * normalizadas[i] = (notas[i] - min) / (max - min);
 * }</pre>
 * 
 * </li>
 * <li>Imprime cada nota junto a su valor normalizado con 2 decimales
 * ({@code System.out.printf}).</li>
 * </ul>
 * </li>
 * <li><b>Parte B — Similitud entre dos perfiles:</b>
 * <ul>
 * <li>Define dos arreglos de gustos (escala {@code 1} a {@code 5} en
 * {@code [Acción, Comedia, Ciencia Ficción]}):
 * 
 * <pre>{@code
 * double[] perfilA = { 5.0, 2.0, 4.0 };
 * double[] perfilB = { 4.0, 2.0, 5.0 };
 * }</pre>
 * 
 * </li>
 * <li>Calcula la distancia euclidiana con un bucle {@code for},
 * {@code Math.pow} y {@code Math.sqrt}:
 * {@code d = sqrt(sum((perfilA[i] - perfilB[i])^2))}.</li>
 * <li>Si {@code d <= 2.0}, indica
 * {@code "Perfiles similares (buena recomendación)"};
 * de lo contrario, {@code "Perfiles distintos"}.</li>
 * </ul>
 * </li>
 * </ol>
 *
 * @since Java 21
 */
public class NormalizationAndSimilarity {

    public static void main(String[] args) {
        double[] notas = { 45.0, 72.5, 90.0, 60.0, 81.5, 100.0 };

        double min = Integer.MAX_VALUE;
        double max = 0;
        double avergae = 0;

        for (double d : notas) {
            min = Math.min(min, d);
            max = Math.max(max, d);
            avergae += d;
        }
        avergae = avergae / notas.length;

        double[] normalizadas = new double[notas.length];
        for (int i = 0; i < normalizadas.length; i++) {
            normalizadas[i] = (notas[i] - min) / (max - min);
        }

        for (int i = 0; i < normalizadas.length; i++) {
            System.out.printf("%.2f -> %.2f\n", notas[i], normalizadas[i]);
        }
    }
}
