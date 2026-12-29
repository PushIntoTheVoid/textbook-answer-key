/**
 * <h2>Clase base {@code Sensor} — Actividad 3.8.3</h2>
 *
 * <p>
 * Define el estado y comportamiento común de un sensor inteligente.
 * </p>
 *
 * <h3>Miembros requeridos</h3>
 * <ul>
 * <li>Atributos privados: {@code codigo}, {@code ubicacion},
 * {@code activo}.</li>
 * <li>Métodos: {@code activar()}, {@code desactivar()} y
 * {@code mostrarEstado()}.</li>
 * </ul>
 *
 * @since Java 21
 */
public class Sensor {
    private String codigo;
    private String ubicacion;
    private boolean activo;

    public Sensor(String codigo, String ubicacion) {
        this.codigo = codigo;
        this.ubicacion = ubicacion;
        this.activo = false;
    }

    public void activar() {
        activo = true;
        System.out.println("Sensor " + codigo + " activado.");
    }

    public void desactivar() {
        activo = false;
        System.out.println("Sensor " + codigo + " desactivado.");
    }

    public void mostrarEstado() {
        System.out.println("Código: " + codigo);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Estado: " + (activo ? "ACTIVO" : "INACTIVO"));
    }

}
