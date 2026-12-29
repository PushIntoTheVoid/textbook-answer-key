/**
 * <h2>Criterio {@code AverageCriterion} — Actividad 3.8.5</h2>
 *
 * <p>
 * Implementa la evaluación enfocada en la nota promedio.
 * </p>
 *
 * @since Java 21
 */
public class AverageCriterion extends EvaluationCriterion {

    @Override
    public String getNombre() {
        return "Criterio por Promedio";
    }

    @Override
    public double evaluar(double promedio, int asistencia) {
        return promedio;
    }
}
