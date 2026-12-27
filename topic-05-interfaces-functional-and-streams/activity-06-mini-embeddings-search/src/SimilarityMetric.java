/**
 * <h2>Interfaz funcional {@code SimilarityMetric} — Actividad 5.6.6</h2>
 *
 * <p>Define una métrica de similitud entre dos vectores numéricos (ej. similitud coseno).</p>
 *
 * @since Java 21
 */
@FunctionalInterface
public interface SimilarityMetric {
    double calculate(double[] a, double[] b);
}
