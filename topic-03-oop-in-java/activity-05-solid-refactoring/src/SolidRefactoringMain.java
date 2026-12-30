/**
 * <h2>Actividad 3.8.5 — Diseño limpio con SOLID (SRP y OCP)</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 3.7.</p>
 *
 * <h3>Contexto del problema</h3>
 * <p>En un sistema académico antiguo una sola clase recibe el tipo de criterio como texto,
 * calcula el puntaje con múltiples {@code if/else}, arma el reporte y lo imprime en consola.
 * Esto viola <b>SRP</b> (mezcla cálculo, formato y salida) y <b>OCP</b> (obliga a editar la
 * misma clase cada vez que surge un nuevo criterio).</p>
 *
 * <h3>Requerimientos</h3>
 * <ol>
 *   <li><b>Abstracción extensible (OCP):</b> Crea {@code abstract class EvaluationCriterion}
 *       con {@code getNombre()} y {@code evaluar(double promedio, int asistencia)}, e implementa
 *       {@code AttendanceCriterion}, {@code AverageCriterion} y {@code MixedCriterion}.</li>
 *   <li><b>Separación de responsabilidades (SRP):</b> Crea {@code ReportFormatter} (solo formatea
 *       texto, sin imprimir) y {@code ConsoleOutput} (solo imprime en consola).</li>
 *   <li><b>Prueba OCP:</b> Agrega {@code HighDemandCriterion} (70% promedio / 30% asistencia,
 *       penalización del 10% si asistencia {@code < 85%}) y evalúa los 4 criterios en un arreglo
 *       sin modificar las clases existentes.</li>
 * </ol>
 *
 * @since Java 21
 */
public class SolidRefactoringMain {

    public static void main(String[] args) {
        String student = "Ana Flores";
        double promedio = 82.5;
        int asistencia = 80;

        // OCP: agregamos HighDemandCriterion sin modificar ReportFormatter ni ConsoleOutput
        EvaluationCriterion[] criteria = {
                new AttendanceCriterion(),
                new AverageCriterion(),
                new MixedCriterion(),
                new HighDemandCriterion()
        };

        // SRP: cada clase cumple una sola responsabilidad
        ReportFormatter formatter = new ReportFormatter();
        ConsoleOutput output = new ConsoleOutput();

        for (EvaluationCriterion criterion : criteria) {
            double score = criterion.evaluar(promedio, asistencia);
            String report = formatter.format(student, promedio, asistencia, criterion, score);
            output.print(report);
        }
    }
}
