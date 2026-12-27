/**
 * <h2>Actividad 1.7.4 — Mejora en rama {@code feature/info-estudiante}</h2>
 *
 * <p>Extiende la salida inicial incorporando la sigla de la materia ({@code SIS-211})
 * y la carrera ({@code Ingeniería de Sistemas}).</p>
 *
 * @since Java 21
 */
public class App {

    public static void main(String[] args) {
        System.out.println("Estudiante: Ana Flores");
        System.out.println("Asignatura: SIS-211 - Técnicas de Programación II");
        System.out.println("Carrera: Ingeniería de Sistemas");
        System.out.println("Java Version: " + System.getProperty("java.version"));
    }
}
