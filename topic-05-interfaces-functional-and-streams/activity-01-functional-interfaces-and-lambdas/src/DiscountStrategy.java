/**
 * <h2>Interfaz funcional {@code DiscountStrategy} — Actividad 5.6.1</h2>
 *
 * <p>Define una estrategia de descuento aplicable mediante expresiones lambda.</p>
 *
 * @since Java 21
 */
@FunctionalInterface
public interface DiscountStrategy {
    double apply(DigitalService service);
}
