/**
 * <h2>Criterio {@code AttendanceCriterion} — Actividad 3.8.5</h2>
 *
 * <p>
 * Implementa la evaluación enfocada en el porcentaje de asistencia.
 * </p>
 *
 * @since Java 21
 */
public class AttendanceCriterion extends EvaluationCriterion {

    @Override
    public String getNombre() {
        return "Criterio por Asistencia";
    }

    @Override
    public double evaluar(double promedio, int asistencia) {
        if (asistencia >= 80) {
            return 2.0;
        } else if (asistencia >= 60) {
            return 1.5;
        } else {
            return 1.0;
        }
    }
}
