/**
 * <h2>Actividad 5.6.4 — {@code Collectors}, {@code flatMap} y <i>lazy evaluation</i></h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 5.5.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li><b>Parte A (Collectors):</b> Genera con {@code Collectors.groupingBy(...)} un
 *       {@code Map<String, Long>} de conteos y un {@code Map<String, Double>} de promedios por categoría.</li>
 *   <li><b>Parte B (flatMap):</b> Aplana una lista de frases usando
 *       {@code flatMap(doc -> Arrays.stream(doc.toLowerCase().split("\s+")))}
 *       para obtener el vocabulario único ordenado.</li>
 *   <li><b>Parte C (Lazy evaluation):</b> Comprueba con {@code .peek(...)} que sin operación
 *       terminal el stream no ejecuta nada, y con {@code .limit(2).toList()} solo procesa lo necesario.</li>
 * </ol>
 *
 * @since Java 21
 */
public class CollectorsAndFlatMapDemo {

    public static void main(String[] args) {
        // TODO: Implementar solución de la Actividad 5.6.4
    }
}
