import java.util.List;
import java.util.Scanner;

/**
 * <h2>Actividad 4.6.4 — Registro de modelos IA y excepciones</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 35 min</p>
 * <p><b>Relación:</b> Subtemas 4.3, 4.4 (base del Lab 3 — {@code AddressBook}).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Implementa {@code ModelInfo}, {@code ModelNotFoundException} y {@code ModelRegistry}.</li>
 *   <li>Crea un menú CRUD en consola (registrar sin duplicados, listar, buscar/actualizar,
 *       eliminar con confirmación {@code S/N}).</li>
 *   <li>Captura {@code NumberFormatException}, {@code IllegalArgumentException} y
 *       {@code ModelNotFoundException} para evitar cierres abruptos.</li>
 * </ol>
 *
 * @since Java 21
 */
public class ModelRegistryMain {

    public static void main(String[] args) {
        ModelRegistry registry = new ModelRegistry();

        try (Scanner sc = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                if (!sc.hasNextLine()) {
                    break;
                }

                try {
                    int opcion = Integer.parseInt(sc.nextLine().trim());

                    switch (opcion) {
                        case 1 -> registrarModelo(sc, registry);
                        case 2 -> listarModelos(registry);
                        case 3 -> buscarModelo(sc, registry);
                        case 4 -> actualizarModelo(sc, registry);
                        case 5 -> eliminarModelo(sc, registry);
                        case 0 -> {
                            System.out.println("Saliendo del registro de modelos IA...");
                            continuar = false;
                        }
                        default -> System.out.println("Opción no válida. Selecciona un número entre 0 y 5.");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Error de formato numérico: ingresa un número válido.");
                } catch (IllegalArgumentException e) {
                    System.err.println("Error de validación: " + e.getMessage());
                } catch (ModelNotFoundException e) {
                    System.err.println("Modelo no encontrado: " + e.getMessage());
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.print("""

                === Registro de Modelos IA ===
                1. Registrar modelo
                2. Listar modelos
                3. Buscar modelo por código
                4. Actualizar modelo
                5. Eliminar modelo
                0. Salir
                Selecciona una opción:\s""");
    }

    private static void registrarModelo(Scanner sc, ModelRegistry registry) {
        System.out.print("Código del modelo (ej. MOD-001): ");
        String codigo = sc.nextLine();
        System.out.print("Nombre del modelo: ");
        String nombre = sc.nextLine();
        System.out.print("Versión (entero positivo): ");
        int version = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Precisión [0.0 - 1.0]: ");
        double precision = Double.parseDouble(sc.nextLine().trim());

        ModelInfo modelo = new ModelInfo(codigo, nombre, version, precision);
        registry.registrar(modelo);
        System.out.println("Modelo registrado correctamente:\n" + modelo);
    }

    private static void listarModelos(ModelRegistry registry) {
        List<ModelInfo> modelos = registry.listar();
        if (modelos.isEmpty()) {
            System.out.println("No hay modelos registrados.");
            return;
        }
        System.out.println("\nModelos registrados (" + modelos.size() + "):");
        for (ModelInfo modelo : modelos) {
            System.out.println(modelo);
        }
    }

    private static void buscarModelo(Scanner sc, ModelRegistry registry) throws ModelNotFoundException {
        System.out.print("Código del modelo a buscar: ");
        String codigo = sc.nextLine();
        ModelInfo encontrado = registry.buscar(codigo);
        System.out.println("\nModelo encontrado:\n" + encontrado);
    }

    private static void actualizarModelo(Scanner sc, ModelRegistry registry) throws ModelNotFoundException {
        System.out.print("Código del modelo a actualizar: ");
        String codigo = sc.nextLine();
        ModelInfo actual = registry.buscar(codigo);
        System.out.println("\nDatos actuales:\n" + actual);

        System.out.print("Nuevo nombre: ");
        String nuevoNombre = sc.nextLine();
        System.out.print("Nueva versión (entero positivo): ");
        int nuevaVersion = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nueva precisión [0.0 - 1.0]: ");
        double nuevaPrecision = Double.parseDouble(sc.nextLine().trim());

        ModelInfo actualizado = registry.actualizar(codigo, nuevoNombre, nuevaVersion, nuevaPrecision);
        System.out.println("Modelo actualizado correctamente:\n" + actualizado);
    }

    private static void eliminarModelo(Scanner sc, ModelRegistry registry) throws ModelNotFoundException {
        System.out.print("Código del modelo a eliminar: ");
        String codigo = sc.nextLine();
        ModelInfo objetivo = registry.buscar(codigo);
        System.out.println("\nModelo a eliminar:\n" + objetivo);

        System.out.print("¿Confirmar eliminación? (S/N): ");
        String confirmacion = sc.nextLine().trim();
        if (confirmacion.equalsIgnoreCase("S")) {
            registry.eliminar(codigo);
            System.out.println("Modelo " + objetivo.getCodigo() + " eliminado.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }
}
