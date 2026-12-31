/**
 * <h2>Entidad {@code ModelInfo} — Actividad 4.6.4</h2>
 *
 * <p>
 * Representa un modelo de IA registrado con {@code codigo}, {@code nombre},
 * {@code version} y {@code precision} ({@code [0.0, 1.0]}).
 * </p>
 *
 * @since Java 21
 */
public class ModelInfo {
    private final String codigo;
    private String nombre;
    private int version;
    private double precision;

    public ModelInfo(String codigo, String nombre, int version, double precision) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del modelo no puede estar vacío.");
        }
        this.codigo = codigo.trim().toUpperCase();
        setNombre(nombre);
        setVersion(version);
        setPrecision(precision);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVersion() {
        return version;
    }

    public double getPrecision() {
        return precision;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del modelo no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setVersion(int version) {
        if (version <= 0) {
            throw new IllegalArgumentException("La versión debe ser un número entero positivo (recibido: " + version + ").");
        }
        this.version = version;
    }

    public void setPrecision(double precision) {
        if (Double.isNaN(precision) || precision < 0.0 || precision > 1.0) {
            throw new IllegalArgumentException(
                    "La precisión debe estar en el rango [0.0, 1.0] (recibido: " + precision + ").");
        }
        this.precision = precision;
    }

    @Override
    public String toString() {
        return """
                Model Information
                =================
                Código:    %s
                Nombre:    %s
                Versión:   v%d
                Precisión: %.2f
                """.formatted(codigo, nombre, version, precision);
    }
}
