/**
 * <h2>Actividad 3.8.5 — Refactorización con SOLID (SRP y OCP)</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 3.7.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Refactoriza un diseño monolítico separando responsabilidades en clases específicas:
 *     <ul>
 *       <li>{@code EvaluationCriterion} y sus subclases ({@code AttendanceCriterion},
 *           {@code AverageCriterion}, {@code MixedCriterion}) aplicando <b>OCP</b>.</li>
 *       <li>{@code ReportFormatter} para dar formato al resultado aplicando <b>SRP</b>.</li>
 *       <li>{@code ConsoleOutput} para imprimir en consola aplicando <b>SRP</b>.</li>
 *     </ul>
 *   </li>
 *   <li>Agrega {@code HighDemandCriterion} verificando que no es necesario modificar
 *       las clases existentes.</li>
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
