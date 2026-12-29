/**
 * <h2>Entidad {@code Researcher} (Investigador) — Actividad 3.8.2</h2>
 *
 * <p>
 * Representa a un investigador que existe de forma independiente al experimento
 * (relación de <b>agregación</b>).
 * </p>
 *
 * <h3>Atributos requeridos</h3>
 * <ul>
 * <li>{@code nombre} ({@code String})</li>
 * <li>{@code especialidad} ({@code String})</li>
 * </ul>
 *
 * @since Java 21
 */
public class Researcher {
    private String nombre;
    private String especialidad;

    public Researcher(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
