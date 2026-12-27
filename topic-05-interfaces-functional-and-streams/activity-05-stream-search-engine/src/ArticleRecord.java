import java.util.List;

/**
 * <h2>Registro {@code ArticleRecord} — Actividad 5.6.5</h2>
 *
 * <p>Representa un artículo consultable por el motor de búsqueda con Streams.</p>
 *
 * @param title    título del artículo
 * @param category categoría temática
 * @param tags     lista de etiquetas asociadas
 * @param views    cantidad de vistas
 * @since Java 21
 */
public record ArticleRecord(String title, String category, List<String> tags, int views) {
}
