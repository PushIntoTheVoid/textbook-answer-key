/**
 * <h2>Subclase {@code ClassifierAgent} — Actividad 3.8.6</h2>
 *
 * <p>Agente encargado de analizar y clasificar eventos del entorno.</p>
 *
 * @since Java 21
 */
public class ClassifierAgent extends Agent {

    public ClassifierAgent(String nombre, int energia) {
        super(nombre, energia);
    }

    @Override
    public void actuar(String evento) {
        String accion = switch (evento) {
            case "DATO_NUEVO" -> {
                consumirEnergia(10);
                yield "Clasificando muestra entrante y asignando etiqueta (-10 energía).";
            }
            case "ANOMALIA" -> {
                consumirEnergia(15);
                yield "Marcando registro como valor atípico (outlier) (-15 energía).";
            }
            case "REPOSO" -> {
                recuperarEnergia(15);
                yield "Recalibrando umbrales y recuperando energía (+15 energía).";
            }
            default -> "Sin acción definida para este evento.";
        };

        System.out.printf("""
                [CLASSIFIER] %s | Evento: %s
                  Acción : %s
                  Energía: %d%%
                """, getNombre(), evento, accion, getEnergia());
    }
}
