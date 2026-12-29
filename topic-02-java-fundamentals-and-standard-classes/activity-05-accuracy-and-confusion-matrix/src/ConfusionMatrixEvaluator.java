/**
 * <h2>Actividad 2.6.5 — Evaluador de aciertos (<i>Accuracy</i> y matriz
 * 2×2)</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo
 * estimado:</b> 30 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> Una <i>matriz de confusión 2×2</i> y la <i>exactitud
 * (accuracy)</i>
 * permiten medir qué tan bien acierta un clasificador binario (por ejemplo, un
 * filtro de spam
 * donde {@code 0 = Normal} y {@code 1 = Spam}).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Declara dos arreglos de prueba con 8 casos:
 * 
 * <pre>{@code
 * int[] reales = { 1, 0, 1, 1, 0, 0, 1, 0 };
 * int[] predichos = { 1, 0, 0, 1, 0, 1, 1, 0 };
 * }</pre>
 * 
 * </li>
 * <li>Crea una matriz {@code int[][] matriz = new int[2][2];} donde
 * {@code matriz[real][predicho]++}
 * acumula cada caso.</li>
 * <li>Recorre ambos arreglos con un {@code for} para llenar la matriz y contar
 * los aciertos
 * ({@code reales[i] == predichos[i]}).</li>
 * <li>Imprime la matriz con bucles anidados y muestra el porcentaje de
 * exactitud.</li>
 * </ol>
 *
 * <h3>Ejemplo de salida esperada</h3>
 * 
 * <pre>{@code
 * Matriz de confusión (filas=Real, columnas=Predicho):
 *         Pred 0  Pred 1
 * Real 0:    3       1
 * Real 1:    1       3
 * Exactitud (Accuracy): 75.00%
 * }</pre>
 *
 * @since Java 21
 */
public class ConfusionMatrixEvaluator {

    public static void main(String[] args) {
        int[] reales = { 1, 0, 1, 1, 0, 0, 1, 0 };
        int[] predichos = { 1, 0, 0, 1, 0, 1, 1, 0 };
        int[][] matriz = new int[2][2];
        int aciertos = 0;

        for (int i = 0; i < reales.length; i++) {
            matriz[reales[i]][predichos[i]]++;
            if (reales[i] == predichos[i]) {
                aciertos++;
            }
        }

        System.out.println("Matriz de confusión (filas=Real, columnas=Predicho):");
        System.out.println("        Pred 0  Pred 1");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.printf("Exactitud (Accuracy): %.2f%%%n", aciertos * 100.0 / reales.length);
    }
}
