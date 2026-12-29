/**
 * <h2>Actividad 3.8.3 — Herencia y sobrecarga en sensores</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo
 * estimado:</b> 30 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtema 3.5 (base del Lab 4).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Crea la clase base {@code Sensor} ({@code codigo}, {@code ubicacion},
 * {@code activo},
 * {@code activar()}, {@code desactivar()}, {@code mostrarEstado()}).</li>
 * <li>Crea {@code TemperatureSensor extends Sensor} con
 * {@code temperaturaActual} y {@code umbralAlerta}.</li>
 * <li>Sobrecarga el constructor (umbral por defecto {@code 35.0} y umbral
 * personalizado).</li>
 * <li>Sobrescribe {@code mostrarEstado()} con {@code @Override} invocando
 * {@code super.mostrarEstado()}
 * y mostrando {@code "ALERTA"} si se supera el umbral.</li>
 * <li>Sobrecarga {@code registrarLectura(double celsius)} y
 * {@code registrarLectura(double valor, String unidad)}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class SensorMain {

    public static void main(String[] args) {
        // Constructor 1: umbral por defecto (35.0 °C)
        TemperatureSensor s1 = new TemperatureSensor("TEMP-01", "Sala de Servidores", 30.0);
        s1.activar();
        System.out.println("--- Lectura inicial (Celsius) ---");
        s1.mostrarEstado();

        // Sobrecarga con Fahrenheit: 104.0 °F = 40.00 °C (> 35.0 -> dispara ALERTA)
        System.out.println("\n--- Lectura en Fahrenheit (104.0 °F) ---");
        s1.registrarLectura(104.0, "F");
        s1.mostrarEstado();

        // Sobrecarga en Celsius: baja a temperatura segura
        System.out.println("\n--- Lectura normalizada (24.5 °C) ---");
        s1.registrarLectura(24.5);
        s1.desactivar();
        s1.mostrarEstado();

        // Constructor 2: umbral personalizado (28.0 °C)
        System.out.println("\n--- Sensor 2 con umbral personalizado (28.0 °C) ---");
        TemperatureSensor s2 = new TemperatureSensor("TEMP-02", "Laboratorio IA", 29.5, 28.0);
        s2.activar();
        s2.mostrarEstado();

        // Prueba con 35.0 °F (~1.67 °C)
        System.out.println("\n--- Sensor 2 en Fahrenheit (35.0 °F) ---");
        s2.registrarLectura(35.0, "F");
        s2.mostrarEstado();
    }
}
