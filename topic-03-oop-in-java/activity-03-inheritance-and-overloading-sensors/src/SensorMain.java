/**
 * <h2>Actividad 3.8.3 — Herencia y sobrecarga en sensores</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 3.5 (base del Lab 4).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Crea la clase base {@code Sensor} ({@code codigo}, {@code ubicacion}, {@code activo},
 *       {@code activar()}, {@code desactivar()}, {@code mostrarEstado()}).</li>
 *   <li>Crea {@code TemperatureSensor extends Sensor} con {@code temperaturaActual} y {@code umbralAlerta}.</li>
 *   <li>Sobrecarga el constructor (umbral por defecto {@code 35.0} y umbral personalizado).</li>
 *   <li>Sobrescribe {@code mostrarEstado()} con {@code @Override} invocando {@code super.mostrarEstado()}
 *       y mostrando {@code "ALERTA"} si se supera el umbral.</li>
 *   <li>Sobrecarga {@code registrarLectura(double celsius)} y
 *       {@code registrarLectura(double valor, String unidad)}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class SensorMain {

    public static void main(String[] args) {
        // TODO: Implementar solución de la Actividad 3.8.3
    }
}
