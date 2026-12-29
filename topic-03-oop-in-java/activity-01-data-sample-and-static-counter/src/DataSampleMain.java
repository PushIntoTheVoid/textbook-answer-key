import edu.uatf.sis211.topic3.model.DataSample;

/**
 * <h2>Actividad 3.8.1 — Clase {@code MuestraDato} ({@code DataSample}) y
 * contador estático</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Inicial-Básico | <b>Tiempo
 * estimado:</b> 25 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtemas 3.1, 3.2, 3.3 (base del Lab 1).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Crea el paquete {@code edu.uatf.sis211.topic3.model} y dentro la clase
 * {@code DataSample}.</li>
 * <li>Define atributos privados: {@code id} autoincremental con
 * {@code private static int contador = 0},
 * {@code etiqueta} ({@code String}), {@code confianza} ({@code double} en
 * {@code [0.0, 1.0]}) y
 * {@code fuente} ({@code String}).</li>
 * <li>Implementa constructor, <i>getters</i>, <i>setters</i> con validación
 * (lanzar {@code IllegalArgumentException} si la etiqueta está vacía o la
 * confianza está fuera de rango),
 * {@code mostrarResumen()} y el método estático
 * {@code getTotalMuestras()}.</li>
 * <li>En esta clase principal, instancia 4 muestras, prueba un caso inválido
 * manejando el error
 * y muestra el total de muestras creadas.</li>
 * </ol>
 *
 * @since Java 21
 */
public class DataSampleMain {

    public static void main(String[] args) {
        DataSample muestra1 = new DataSample("Muestra 1", 0.9, "Fuente 1");
        DataSample muestra2 = new DataSample("Muestra 2", 0.8, "Fuente 2");
        DataSample muestra3 = new DataSample("Muestra 3", 0.7, "Fuente 3");
        DataSample muestra4 = new DataSample("Muestra 4", 0.6, "Fuente 4");

        muestra1.mostrarResumen();
        muestra2.mostrarResumen();
        muestra3.mostrarResumen();
        muestra4.mostrarResumen();

        // Prueba de validación con caso inválido
        try {
            new DataSample("", 1.5, "Fuente X");
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado (etiqueta vacía): " + e.getMessage());
        }

        try {
            muestra1.setConfidence(1.25);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado (confianza fuera de rango): " + e.getMessage());
        }

        System.out.println("Total de muestras creadas: " + DataSample.getTotalMuestras());
    }
}
