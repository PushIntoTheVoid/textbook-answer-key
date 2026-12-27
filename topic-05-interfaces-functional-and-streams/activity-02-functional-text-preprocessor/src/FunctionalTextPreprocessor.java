/**
 * <h2>Actividad 5.6.2 — Preprocesador con {@code java.util.function}</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo estimado:</b> 25 min</p>
 * <p><b>Relación:</b> Subtemas 5.2, 5.3.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Parte de la lista:
 *     <pre>{@code
 * List<String> entradas = List.of("  Hola Java 21  ", "", "   ", "AI", "  Streams y Lambdas  ");
 *     }</pre>
 *   </li>
 *   <li>Define tres bloques reutilizables de {@code java.util.function}:
 *     <ul>
 *       <li>{@code Predicate<String>}: textos no vacíos con longitud {@code >= 4} tras {@code trim()}.</li>
 *       <li>{@code Function<String, String>}: compuesta con {@code .andThen(...)} usando
 *           {@code String::trim} y {@code String::toLowerCase}.</li>
 *       <li>{@code Consumer<String>}: {@code System.out::println}.</li>
 *     </ul>
 *   </li>
 *   <li>Aplica los tres componentes sin modificar {@code entradas}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class FunctionalTextPreprocessor {

    public static void main(String[] args) {
        // TODO: Implementar solución de la Actividad 5.6.2
    }
}
