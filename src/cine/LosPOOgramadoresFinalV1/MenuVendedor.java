
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MenuVendedor {

    // ATRIBUTOS
    private VendedorDulceria vendedor;
    private GestorArchivos gestorArchivos;

    // CONSTRUCTOR
    public MenuVendedor(VendedorDulceria vendedor,
                        GestorArchivos gestorArchivos) {
        this.vendedor = vendedor;
        this.gestorArchivos = gestorArchivos;
    }

    // GETTERS Y SETTERS
    public VendedorDulceria getVendedor() {
        return vendedor;
    }

    public void setVendedor(VendedorDulceria vendedor) {
        this.vendedor = vendedor;
    }

    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    public void setGestorArchivos(GestorArchivos gestorArchivos) {
        this.gestorArchivos = gestorArchivos;
    }

    // MENU PRINCIPAL DEL VENDEDOR
    public void mostrarMenu() {
        mostrarMenu(new Scanner(System.in));
    }

    // VERSION QUE REUTILIZA EL SCANNER DEL SISTEMA
    public void mostrarMenu(Scanner scanner) {

        int opcion = -1;

        do {
            System.out.println("\n==============================");
            System.out.println("     MENU DEL VENDEDOR");
            System.out.println("==============================");

            System.out.println("Vendedor: "
                    + vendedor.getNombreCompleto());

            System.out.println("1. Consultar historial de pedidos");
            System.out.println("2. Consultar pedidos asignados");
            System.out.println("0. Cerrar sesion");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(
                        scanner.nextLine().trim()
                );

                switch (opcion) {
                    case 1:
                        mostrarHistorial();
                        break;

                    case 2:
                        mostrarPedidosAsignados();
                        break;

                    case 0:
                        System.out.println("Cerrando sesion del vendedor...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }

        } while (opcion != 0);
    }

    // MOSTRAR HISTORIAL DEL VENDEDOR
    public void mostrarHistorial() {

        System.out.println("\n=== HISTORIAL DE PEDIDOS ===");

        File archivo = obtenerArchivoHistorial();

        if (!archivo.exists()) {
            System.out.println("No hay historial registrado.");
            return;
        }

        try (Scanner lector = new Scanner(archivo)) {

            while (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error al leer el historial: "
                    + e.getMessage());
        }
    }

    // MOSTRAR PEDIDOS ASIGNADOS
    public void mostrarPedidosAsignados() {

        System.out.println("\n=== PEDIDOS ASIGNADOS ===");

        File archivo = obtenerArchivoHistorial();

        if (!archivo.exists()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        boolean encontrados = false;

        try (Scanner lector = new Scanner(archivo)) {

            while (lector.hasNextLine()) {

                String linea = lector.nextLine();

                if (linea.contains("Asignada:")
                        || linea.contains("ASIGNADO")) {

                    System.out.println(linea);
                    encontrados = true;
                }
            }

            if (!encontrados) {
                System.out.println("No hay asignaciones registradas.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error al consultar pedidos: "
                    + e.getMessage());
        }
    }

    // ARCHIVO DE HISTORIAL
    private File obtenerArchivoHistorial() {

        File carpeta = new File("ArchivosAplicacion");

        return new File(
                carpeta,
                "historial_" + vendedor.getNickname() + ".txt"
        );
    }
}
