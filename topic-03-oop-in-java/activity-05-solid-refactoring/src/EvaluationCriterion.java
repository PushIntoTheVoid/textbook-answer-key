/**
 * <h2>Abstracción {@code EvaluationCriterion} (OCP) — Actividad 3.8.5</h2>
 *
 * <p>
 * Define el contrato extensible para evaluar desempeño sin modificar clases
 * existentes.
 * </p>
 *
 * @since Java 21
 */
public abstract class EvaluationCriterion {

    public abstract String getNombre();

    public abstract double evaluar(double promedio, int asistencia);
}
