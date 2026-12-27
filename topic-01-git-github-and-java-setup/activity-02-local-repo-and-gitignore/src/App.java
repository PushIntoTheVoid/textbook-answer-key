/**
 * <h2>Actividad 1.7.2 — Programa mínimo en Java 21</h2>
 *
 * <p>Muestra el nombre del estudiante y la versión activa de Java para comprobar
 * la compilación hacia {@code bin/} y el funcionamiento de {@code .gitignore}.</p>
 *
 * @since Java 21
 */
public class App {

    public static void main(String[] args) {
        System.out.println("Estudiante: Ana Flores");
        System.out.println("Java Version: " + System.getProperty("java.version"));
    }
}
