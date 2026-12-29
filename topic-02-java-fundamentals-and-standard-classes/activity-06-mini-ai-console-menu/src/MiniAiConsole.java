import java.util.Scanner;

/**
 * <h2>Actividad 2.6.6 — Menú integrador de Mini-IA (Desafío)</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual (Desafío) | <b>Nivel:</b> Integrador | <b>Tiempo
 * estimado:</b> 35 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> Integrar múltiples módulos simples de análisis en una
 * aplicación interactiva de consola.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Implementa un menú repetitivo usando {@code while} y {@code switch}:
 *
 * <pre>{@code
 * === MINI-IA CONSOLE (JAVA 21) ===
 * 1. Evaluar riesgo académico
 * 2. Analizar sentimiento de una frase
 * 3. Normalizar un conjunto de notas
 * 4. Salir
 * Elige una opción:
 * }</pre>
 *
 * </li>
 * <li>Lee la opción como {@code String} ({@code scanner.nextLine()}) y
 * conviértela con {@code Integer.parseInt(...)} (o valida que sea numérica)
 * para evitar problemas de salto de línea en {@code Scanner}.</li>
 * <li>Reutiliza la lógica de las Actividades 2, 3 y 4 dentro de cada opción del
 * {@code switch}.</li>
 * <li>Permite al usuario ejecutar tantas pruebas como desee hasta elegir la
 * opción {@code 4}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class MiniAiConsole {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean salir = false;

            while (!salir) {
                System.out.println("=== MINI-IA CONSOLE (JAVA 21) ===");
                System.out.println("1. Evaluar riesgo académico");
                System.out.println("2. Analizar sentimiento de una frase");
                System.out.println("3. Normalizar un conjunto de notas");
                System.out.println("4. Salir");
                System.out.print("Elige una opción: ");

                int opcion;
                try {
                    opcion = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    opcion = 0;
                }

                switch (opcion) {
                    case 1 -> evaluateAcademicRisk(sc);
                    case 2 -> analyzeSentiment(sc);
                    case 3 -> normalizeGrades(sc);
                    case 4 -> {
                        salir = true;
                        System.out.println("Saliendo...");
                    }
                    default -> System.out.println("Opción inválida. Intenta de nuevo.");
                }

                System.out.println();
            }
        }
    }

    private static void evaluateAcademicRisk(Scanner sc) {
        try {
            System.out.print("Horas de estudio por semana: ");
            int studyHours = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Porcentaje de asistencia (0-100): ");
            int attendancePercentage = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Nota promedio (0-100): ");
            double averageGrade = Double.parseDouble(sc.nextLine().trim());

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
        } catch (NumberFormatException e) {
            System.out.println("Error: ingresa valores numéricos válidos.");
        }
    }

    private static void analyzeSentiment(Scanner sc) {
        final String[] positivas = { "bueno", "excelente", "genial", "rapido", "util" };
        final String[] negativas = { "malo", "lento", "error", "pesimo", "dificil" };

        String cleaned;
        do {
            System.out.print("Escribe una reseña: ");
            cleaned = sc.nextLine().toLowerCase().replaceAll("[\\p{Punct}¡¿]", "").trim();
        } while (cleaned.isBlank());

        String[] words = cleaned.split("\\s+");
        int pos = 0;
        int neg = 0;

        for (String word : words) {
            for (String posWord : positivas) {
                if (word.equals(posWord)) {
                    pos++;
                    break;
                }
            }
            for (String negWord : negativas) {
                if (word.equals(negWord)) {
                    neg++;
                    break;
                }
            }
        }

        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);

        if (pos > neg) {
            System.out.println("Sentimiento: Positivo");
        } else if (neg > pos) {
            System.out.println("Sentimiento: Negativo");
        } else {
            System.out.println("Sentimiento: Neutral");
        }
    }

    private static void normalizeGrades(Scanner sc) {
        try {
            System.out.print("Ingrese la cantidad de notas: ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n <= 0) {
                System.out.println("Error: la cantidad de notas debe ser mayor que 0.");
                return;
            }

            double[] notas = new double[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese la nota " + (i + 1) + ": ");
                notas[i] = Double.parseDouble(sc.nextLine().trim());
            }

            double min = notas[0];
            double max = notas[0];
            double sum = 0;

            for (double nota : notas) {
                min = Math.min(min, nota);
                max = Math.max(max, nota);
                sum += nota;
            }
            double average = sum / notas.length;

            double[] normalizadas = new double[notas.length];
            double rango = max - min;
            for (int i = 0; i < normalizadas.length; i++) {
                normalizadas[i] = (rango == 0) ? 0.0 : (notas[i] - min) / rango;
            }

            System.out.printf("%nMin: %.2f | Max: %.2f | Promedio: %.2f%n", min, max, average);
            for (int i = 0; i < normalizadas.length; i++) {
                System.out.printf("%.2f -> %.2f%n", notas[i], normalizadas[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: ingresa valores numéricos válidos.");
        }
    }
}
