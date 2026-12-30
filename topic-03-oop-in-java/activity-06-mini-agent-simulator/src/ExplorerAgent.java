/**
 * <h2>Subclase {@code ExplorerAgent} — Actividad 3.8.6</h2>
 *
 * <p>
 * Agente especializado en explorar y recolectar nuevos datos ante eventos del
 * entorno.
 * </p>
 *
 * @since Java 21
 */
public class ExplorerAgent extends Agent {

    public ExplorerAgent(String nombre, int energia) {
        super(nombre, energia);
    }

    @Override
    public void actuar(String evento) {
        String accion = switch (evento) {
            case "DATO_NUEVO" -> {
                consumirEnergia(15);
                yield "Recolectando y explorando nuevas fuentes de datos (-15 energía).";
            }
            case "ANOMALIA" -> {
                consumirEnergia(10);
                yield "Rastreando el origen de la anomalía en el entorno (-10 energía).";
            }
            case "REPOSO" -> {
                recuperarEnergia(20);
                yield "Entrando en modo de recarga en base (+20 energía).";
            }
            default -> "Esperando instrucciones para evento desconocido.";
        };

        System.out.printf("""
                [EXPLORER] %s | Evento: %s
                  Acción : %s
                  Energía: %d%%
                """, getNombre(), evento, accion, getEnergia());
    }
}
