import java.util.Scanner;

/**
 * <h2>Actividad 2.6.1 — Registro de datos (<i>Features</i>)</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Inicial | <b>Tiempo
 * estimado:</b> 15 min
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> En Machine Learning, cada fila de un <i>dataset</i>
 * representa
 * un registro compuesto por características (<i>features</i>).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Implementa esta clase para leer por consola con {@code Scanner}:
 * <ul>
 * <li>{@code String nombre} (tipo de referencia)</li>
 * <li>{@code int edad} (primitivo)</li>
 * <li>{@code double promedio} (primitivo)</li>
 * <li>{@code boolean asisteRegularmente} (primitivo)</li>
 * </ul>
 * </li>
 * <li>Valida que {@code nombre} no esté vacío usando {@code nombre.isBlank()}.
 * Si está vacío, muestra un aviso.</li>
 * <li>Obtén la fecha actual con {@code java.time.LocalDate.now()} y muestra
 * la ficha ordenada en consola.</li>
 * </ol>
 *
 * <h3>Ejemplo de salida esperada</h3>
 * 
 * <pre>{@code
 * === FICHA DE REGISTRO (2026-03-15) ===
 * Nombre: Ana Flores
 * Edad: 19
 * Promedio: 84.5
 * Asistencia regular: true
 * }</pre>
 *
 * @since Java 21
 */
public class StudentRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        int age = sc.nextInt();
        double average = sc.nextDouble();
        boolean attendsRegularly = sc.nextBoolean();

        if (name.isBlank()) {
            System.out.println("Name is required");
        }
        if (age < 0 || age > 150) {
            System.out.println("Age is invalid");
        }
        if (average < 0 || average > 100) {
            System.out.println("Average is invalid");
        }

        else {
            String data = """
                    === FICHA DE REGISTRO (%tF) ===
                    Nombre: %s
                    Edad: %d
                    Promedio: %.2f
                    Asistencia regular: %s
                    """.formatted(java.time.LocalDate.now(), name, age, average, attendsRegularly);

            System.out.println(data);
        }

        sc.close();
    }

}
