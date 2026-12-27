/**
 * <h2>Registro {@code PredictionRecord} — Actividad 5.6.3</h2>
 *
 * <p>Representa una predicción de un modelo con categoría, nivel de confianza y acierto.</p>
 *
 * @param category   categoría predicha (ej. {@code "SPAM"}, {@code "NORMAL"}, {@code "URGENTE"})
 * @param confidence confianza en {@code [0.0, 1.0]}
 * @param correct    {@code true} si la predicción fue acertada
 * @since Java 21
 */
public record PredictionRecord(String category, double confidence, boolean correct) {
}
