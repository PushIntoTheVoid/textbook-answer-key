/**
 * <h2>Clase {@code ReportFormatter} (SRP) — Actividad 3.8.5</h2>
 *
 * <p>
 * Responsabilidad única: construir el texto formateado del reporte de
 * evaluación.
 * </p>
 *
 * @since Java 21
 */
public class ReportFormatter {

    public String format(String student, double promedio, int asistencia, EvaluationCriterion criterion, double score) {
        return """
                === REPORTE DE EVALUACIÓN ===
                Estudiante : %s
                Promedio   : %.2f | Asistencia: %d%%
                Criterio   : %s
                Puntaje    : %.2f
                """.formatted(student, promedio, asistencia, criterion.getNombre(), score);
    }
}
