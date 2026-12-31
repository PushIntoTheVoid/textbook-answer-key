import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/**
 * <h2>Clase {@code ModelRegistry} (Registro de modelos IA) — Actividad 4.6.4</h2>
 *
 * <p>Gestiona operaciones CRUD sobre un {@code HashMap<String, ModelInfo>} usando
 * el código del modelo como clave única.</p>
 *
 * @since Java 21
 */
public class ModelRegistry {
    private final HashMap<String, ModelInfo> modelos;

    public ModelRegistry() {
        this.modelos = new HashMap<>();
    }

    public void registrar(ModelInfo modelo) {
        if (modelo == null) {
            throw new IllegalArgumentException("El modelo no puede ser nulo.");
        }
        String clave = modelo.getCodigo();
        if (modelos.containsKey(clave)) {
            throw new IllegalArgumentException("Ya existe un modelo registrado con el código: " + clave);
        }
        modelos.put(clave, modelo);
    }

    public List<ModelInfo> listar() {
        return modelos.values()
                .stream()
                .sorted(Comparator.comparing(ModelInfo::getCodigo))
                .toList();
    }

    public ModelInfo buscar(String codigo) throws ModelNotFoundException {
        String clave = normalizarCodigo(codigo);
        ModelInfo modelo = modelos.get(clave);
        if (modelo == null) {
            throw new ModelNotFoundException("No se encontró ningún modelo con el código: " + clave);
        }
        return modelo;
    }

    public ModelInfo actualizar(String codigo, String nuevoNombre, int nuevaVersion, double nuevaPrecision)
            throws ModelNotFoundException {
        ModelInfo existente = buscar(codigo);
        // Validar antes de mutar para evitar actualizaciones parciales
        ModelInfo validado = new ModelInfo(existente.getCodigo(), nuevoNombre, nuevaVersion, nuevaPrecision);
        existente.setNombre(validado.getNombre());
        existente.setVersion(validado.getVersion());
        existente.setPrecision(validado.getPrecision());
        return existente;
    }

    public ModelInfo eliminar(String codigo) throws ModelNotFoundException {
        String clave = normalizarCodigo(codigo);
        ModelInfo eliminado = modelos.remove(clave);
        if (eliminado == null) {
            throw new ModelNotFoundException("No se puede eliminar: no existe el modelo con código " + clave);
        }
        return eliminado;
    }

    public boolean estaVacio() {
        return modelos.isEmpty();
    }

    public int cantidad() {
        return modelos.size();
    }

    private String normalizarCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del modelo no puede estar vacío.");
        }
        return codigo.trim().toUpperCase();
    }
}
