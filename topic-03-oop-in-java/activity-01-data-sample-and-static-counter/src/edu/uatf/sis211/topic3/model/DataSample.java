package edu.uatf.sis211.topic3.model;

/**
 * <h2>Modelo {@code DataSample} — Actividad 3.8.1</h2>
 *
 * <p>
 * Representa una muestra de datos encapsulada con identificador autoincremental
 * mediante un contador estático ({@code static}).
 * </p>
 *
 * <h3>Miembros requeridos</h3>
 * <ul>
 * <li>Atributos privados: {@code id} ({@code int}), {@code etiqueta}
 * ({@code String}),
 * {@code confianza} ({@code double} en {@code [0.0, 1.0]}), {@code fuente}
 * ({@code String})
 * y {@code private static int contador = 0}.</li>
 * <li>Constructor, <i>getters</i> y <i>setters</i> con validación
 * ({@code IllegalArgumentException}).</li>
 * <li>Método {@code mostrarResumen()} y método estático
 * {@code getTotalMuestras()}.</li>
 * </ul>
 *
 * @since Java 21
 */
public class DataSample {
    private static int counter = 0;
    private final int id;
    private String tag;
    private double confidence;
    private String source;

    public DataSample(String tag, double confidence, String source) {
        setTag(tag);
        setConfidence(confidence);
        this.source = source;
        this.id = ++counter;
    }

    public int getId() {
        return this.id;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException("La etiqueta no puede ser nula o estar vacía");
        } else {
            this.tag = tag;
        }
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        if (confidence < 0.0 || confidence > 1.0) {
            throw new IllegalArgumentException("La confianza debe estar entre 0.0 y 1.0");
        } else {
            this.confidence = confidence;
        }
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public static int getTotalMuestras() {
        return counter;
    }

    public void mostrarResumen() {
        System.out.println("ID: " + id + ", Tag: " + tag + ", Confianza: " + confidence + ", Fuente: " + source);
    }
}
