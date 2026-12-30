/**
 * <h2>Subclase {@code AlertAgent} — Actividad 3.8.6</h2>
 *
 * <p>Agente especializado en emitir alertas ante anomalías del entorno.</p>
 *
 * @since Java 21
 */
public class AlertAgent extends Agent {

    public AlertAgent(String nombre, int energia) {
        super(nombre, energia);
    }

    @Override
    public void actuar(String evento) {
        String accion = switch (evento) {
            case "DATO_NUEVO" -> {
                consumirEnergia(5);
                yield "Monitoreando dato nuevo en segundo plano (-5 energía).";
            }
            case "ANOMALIA" -> {
                consumirEnergia(20);
                yield "ALERTA CRÍTICA emitida al panel de control (-20 energía).";
            }
            case "REPOSO" -> {
                recuperarEnergia(15);
                yield "Sistema de alertas en espera y recargando (+15 energía).";
            }
            default -> "Evento registrado sin alerta.";
        };

        System.out.printf("""
                [ALERT] %s | Evento: %s
                  Acción : %s
                  Energía: %d%%
                """, getNombre(), evento, accion, getEnergia());
    }
}
