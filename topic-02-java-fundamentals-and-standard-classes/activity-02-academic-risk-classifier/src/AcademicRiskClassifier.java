import java.util.Scanner;

/**
 * <h2>Actividad 2.6.2 — Clasificador de riesgo académico</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Inicial | <b>Tiempo
 * estimado:</b> 25 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> Un <i>clasificador basado en reglas</i> asigna una
 * categoría
 * evaluando condiciones sobre los datos de entrada.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Solicita por consola para un estudiante:
 * <ul>
 * <li>Horas de estudio por semana ({@code int})</li>
 * <li>Porcentaje de asistencia ({@code int}, de {@code 0} a {@code 100})</li>
 * <li>Nota promedio ({@code double}, de {@code 0} a {@code 100})</li>
 * </ul>
 * </li>
 * <li>Calcula un {@code puntajeRiesgo} inicializado en {@code 0} sumando puntos
 * según reglas simples:
 * <ul>
 * <li>Si horas de estudio {@code < 5} → {@code +2} puntos; si está entre
 * {@code 5} y {@code 9} → {@code +1} punto.</li>
 * <li>Si asistencia {@code < 70} → {@code +3} puntos; si está entre {@code 70}
 * y {@code 84} → {@code +1} punto.</li>
 * <li>Si promedio {@code < 51} → {@code +3} puntos; si está entre {@code 51} y
 * {@code 70} → {@code +1} punto.</li>
 * </ul>
 * </li>
 * <li>Clasifica el resultado con {@code if / else if / else}:
 * <ul>
 * <li>{@code 0–2}: {@code BAJO}</li>
 * <li>{@code 3–5}: {@code MEDIO}</li>
 * <li>{@code 6 o más}: {@code ALTO}</li>
 * </ul>
 * </li>
 * <li>Usa un {@code switch} sobre la categoría ({@code "BAJO"},
 * {@code "MEDIO"}, {@code "ALTO"})
 * para imprimir una recomendación personalizada.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AcademicRiskClassifier {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Horas de estudio por semana: ");
            int studyHours = sc.nextInt();

            System.out.print("Porcentaje de asistencia (0-100): ");
            int attendancePercentage = sc.nextInt();

            System.out.print("Nota promedio (0-100): ");
            double averageGrade = sc.nextDouble();

            boolean isValid = true;
            if (studyHours < 0) {
                System.out.println("Error: las horas de estudio no pueden ser negativas.");
                isValid = false;
            }
            if (attendancePercentage < 0 || attendancePercentage > 100) {
                System.out.println("Error: el porcentaje de asistencia debe estar entre 0 y 100.");
                isValid = false;
            }
            if (averageGrade < 0 || averageGrade > 100) {
                System.out.println("Error: la nota promedio debe estar entre 0 y 100.");
                isValid = false;
            }

            if (!isValid) {
                return;
            }

            int riskScore = 0;

            if (studyHours < 5) {
                riskScore += 2;
            } else if (studyHours <= 9) {
                riskScore += 1;
            }

            if (attendancePercentage < 70) {
                riskScore += 3;
            } else if (attendancePercentage <= 84) {
                riskScore += 1;
            }

            if (averageGrade < 51) {
                riskScore += 3;
            } else if (averageGrade <= 70) {
                riskScore += 1;
            }

            String category;
            if (riskScore <= 2) {
                category = "BAJO";
            } else if (riskScore <= 5) {
                category = "MEDIO";
            } else {
                category = "ALTO";
            }

            String recommendation = switch (category) {
                case "BAJO" -> "Excelente desempeño, mantén tu ritmo actual de estudio.";
                case "MEDIO" -> "Considera aumentar las horas de estudio y reforzar tu asistencia.";
                case "ALTO" -> "Prioriza tutorías, mejora tu asistencia y aumenta las horas de estudio.";
                default -> "Categoría no reconocida.";
            };

            System.out.printf("""
                    %n=== RESULTADO DEL CLASIFICADOR ===
                    Puntaje de riesgo: %d
                    Categoría: %s
                    Recomendación: %s%n""", riskScore, category, recommendation);
        }
    }
}
