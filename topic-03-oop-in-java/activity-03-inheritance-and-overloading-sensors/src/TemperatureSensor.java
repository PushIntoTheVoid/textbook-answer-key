/**
 * <h2>Subclase {@code TemperatureSensor} — Actividad 3.8.3</h2>
 *
 * <p>Extiende {@code Sensor} agregando temperatura actual y umbral de alerta,
 * practicando herencia ({@code super}), sobreescritura ({@code @Override}) y sobrecarga.</p>
 *
 * <h3>Miembros requeridos</h3>
 * <ul>
 *   <li>Atributos: {@code temperaturaActual} ({@code double}) y {@code umbralAlerta} ({@code double}).</li>
 *   <li>Constructores sobrecargados (umbral por defecto {@code 35.0} y umbral personalizado).</li>
 *   <li>Sobreescritura de {@code mostrarEstado()} llamando a {@code super.mostrarEstado()}.</li>
 *   <li>Métodos sobrecargados {@code registrarLectura(double celsius)} y
 *       {@code registrarLectura(double valor, String unidad)} (convierte {@code "F"} a Celsius).</li>
 * </ul>
 *
 * @since Java 21
 */
public class TemperatureSensor extends Sensor {
    // TODO: Implementar constructores sobrecargados, @Override y registrarLectura(...)
}
