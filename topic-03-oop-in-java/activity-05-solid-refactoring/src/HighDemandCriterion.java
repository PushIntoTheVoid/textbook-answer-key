/**
 * <h2>Criterio {@code HighDemandCriterion} (Extensión OCP) — Actividad
 * 3.8.5</h2>
 *
 * <p>
 * Nuevo criterio agregado para demostrar el principio Abierto/Cerrado (OCP)
 * sin modificar el código existente.
 * </p>
 *
 * @since Java 21
 */
public class HighDemandCriterion extends EvaluationCriterion {

    @Override
    public String getNombre() {
        return "Criterio Exigencia Alta (70% promedio / 30% asistencia)";
    }

    @Override
    public double evaluar(double promedio, int asistencia) {
        double score = (promedio * 0.70) + (asistencia * 0.30);
        // Penalización si la asistencia es menor al 85%
        return asistencia < 85 ? score * 0.90 : score;
    }
}
