/**
 * <h2>Subclase {@code TemperatureSensor} — Actividad 3.8.3</h2>
 *
 * <p>
 * Extiende {@code Sensor} agregando temperatura actual y umbral de alerta,
 * practicando herencia ({@code super}), sobreescritura ({@code @Override}) y
 * sobrecarga.
 * </p>
 *
 * <h3>Miembros requeridos</h3>
 * <ul>
 * <li>Atributos: {@code temperaturaActual} ({@code double}) y
 * {@code umbralAlerta} ({@code double}).</li>
 * <li>Constructores sobrecargados (umbral por defecto {@code 35.0} y umbral
 * personalizado).</li>
 * <li>Sobreescritura de {@code mostrarEstado()} llamando a
 * {@code super.mostrarEstado()}.</li>
 * <li>Métodos sobrecargados {@code registrarLectura(double celsius)} y
 * {@code registrarLectura(double valor, String unidad)} (convierte {@code "F"}
 * a Celsius).</li>
 * </ul>
 *
 * @since Java 21
 */
public class TemperatureSensor extends Sensor {
    private double temperaturaActual;
    private double umbralAlerta;

    public TemperatureSensor(String codigo, String ubicacion, double temperaturaActual, double umbralAlerta) {
        super(codigo, ubicacion);
        this.temperaturaActual = temperaturaActual;
        this.umbralAlerta = umbralAlerta;
    }

    public TemperatureSensor(String codigo, String ubicacion, double temperaturaActual) {
        this(codigo, ubicacion, temperaturaActual, 35.0);
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.printf("Temperatura actual: %.2f °C%n", temperaturaActual);
        System.out.println("Umbral de alerta: " + umbralAlerta);
        if (temperaturaActual > umbralAlerta) {
            System.out.println("ALERTA");
        }
    }

    public void registrarLectura(double celsius) {
        this.temperaturaActual = celsius;
    }

    public void registrarLectura(double valor, String unidad) {
        if ("F".equalsIgnoreCase(unidad)) {
            this.temperaturaActual = (valor - 32) * 5 / 9;
        } else {
            this.temperaturaActual = valor;
        }
    }
}
