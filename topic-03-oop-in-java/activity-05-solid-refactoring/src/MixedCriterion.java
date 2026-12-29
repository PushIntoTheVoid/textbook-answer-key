/**
 * <h2>Criterio {@code MixedCriterion} — Actividad 3.8.5</h2>
 *
 * <p>
 * Implementa la evaluación combinando promedio y asistencia.
 * </p>
 *
 * @since Java 21
 */
public class MixedCriterion extends EvaluationCriterion {

    @Override
    public String getNombre() {
        return "Criterio Mixto (50% promedio / 50% asistencia)";
    }

    @Override
    public double evaluar(double promedio, int asistencia) {
        return (promedio + asistencia) / 2.0;
    }
}
