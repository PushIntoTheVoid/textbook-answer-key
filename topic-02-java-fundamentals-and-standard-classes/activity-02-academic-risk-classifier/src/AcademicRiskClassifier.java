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
        Scanner sc = new Scanner(System.in);

        int horasEstudio = sc.nextInt();
        int procentajeAsistencia = sc.nextInt();
        double notaPromedio = sc.nextDouble();

        int puntajeRiesgo = 0;

        if (horasEstudio < 5) {
            puntajeRiesgo += 2;
        } else if (horasEstudio >= 5 && horasEstudio <= 9) {
            puntajeRiesgo += 1;
        }

        if (procentajeAsistencia < 70) {
            puntajeRiesgo += 3;
        } else if (procentajeAsistencia >= 70 && procentajeAsistencia <= 84) {
            puntajeRiesgo += 1;
        }

        if (notaPromedio < 51) {
            puntajeRiesgo += 3;
        } else if (notaPromedio >= 51 && notaPromedio <= 70) {
            puntajeRiesgo += 1;
        }

        String categoria;
        if (puntajeRiesgo >= 0 && puntajeRiesgo <= 2) {
            categoria = "BAJO";
        } else if (puntajeRiesgo >= 3 && puntajeRiesgo <= 5) {
            categoria = "MEDIO";
        } else {
            categoria = "ALTO";
        }

        System.out.println(categoria);

        switch (categoria) {
            case "BAJO":
                System.out.println("Recomendación: Excelente desempeño, mantén el ritmo.");
                break;
            case "MEDIO":
                System.out.println("Recomendación: Considera aumentar las horas de estudio.");
                break;
            case "ALTO":
                System.out.println("Recomendación: Busca apoyo adicional para mejorar.");
                break;
        }

        sc.close();
    }
}
