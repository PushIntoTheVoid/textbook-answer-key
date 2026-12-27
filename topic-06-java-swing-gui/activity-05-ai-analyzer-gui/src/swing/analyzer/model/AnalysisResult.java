package swing.analyzer.model;

/**
 * <h2>Modelo {@code AnalysisResult} — Actividad 6.6.5</h2>
 *
 * <p>Encapsula el resultado del análisis (categoría detectada y resumen explicativo).</p>
 *
 * @param label   etiqueta del resultado (ej. {@code "POSITIVO"}, {@code "NEUTRAL"}, {@code "NEGATIVO"})
 * @param summary descripción breve del resultado
 * @since Java 21
 */
public record AnalysisResult(String label, String summary) {
}
