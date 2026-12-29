/**
 * <h2>Clase abstracta {@code AiModel} — Actividad 3.8.4</h2>
 *
 * <p>
 * Define la abstracción base para modelos de predicción numérica.
 * </p>
 *
 * <h3>Miembros requeridos</h3>
 * <ul>
 * <li>Atributo {@code nombre} ({@code String}).</li>
 * <li>Método abstracto {@code public abstract double predecir(double x);}.</li>
 * <li>Método concreto {@code mostrarPrediccion(double x)}.</li>
 * </ul>
 *
 * @since Java 21
 */
public abstract class AiModel {
    private String nombre;

    public AiModel(String nombre) {
        this.nombre = nombre;
    }

    public abstract double predecir(double x);

    public void mostrarPrediccion(double x) {
        System.out.printf("Predicción de %s para x = %.2f es %.2f%n", nombre, x, predecir(x));
    }
}
