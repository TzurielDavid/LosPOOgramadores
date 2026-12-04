import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Clase que maneja el menu del vendedor de la dulceria en la consola. Despues de que el
 * vendedor inicia sesion, le permite consultar su historial de pedidos y los pedidos
 * que tiene asignados. La informacion se lee del archivo de historial del vendedor.
 *
 * @version 1.0
 */

public class MenuVendedor {

    // ATRIBUTOS
    /** Vendedor que inicio sesion. */
    private VendedorDulceria vendedor;
    /** Gestor de archivos del sistema. */
    private GestorArchivos gestorArchivos;

    // CONSTRUCTOR
    /**
     * Metodo constructor que crea un MenuVendedor.
     *
     * @param vendedor vendedor que inicio sesion
     * @param gestorArchivos gestor de archivos del sistema
     */
    public MenuVendedor(VendedorDulceria vendedor,
                        GestorArchivos gestorArchivos) {
        this.vendedor = vendedor;
        this.gestorArchivos = gestorArchivos;
    }

    // GETTERS Y SETTERS
    /**
     * Devuelve el vendedor del menu.
     *
     * @return el vendedor
     */
    public VendedorDulceria getVendedor() {
        return vendedor;
    }

    /**
     * Cambia el vendedor del menu.
     *
     * @param vendedor nuevo vendedor
     */
    public void setVendedor(VendedorDulceria vendedor) {
        this.vendedor = vendedor;
    }

    /**
     * Devuelve el gestor de archivos.
     *
     * @return el gestor de archivos
     */
    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    /**
     * Cambia el gestor de archivos.
     *
     * @param gestorArchivos nuevo gestor de archivos
     */
    public void setGestorArchivos(GestorArchivos gestorArchivos) {
        this.gestorArchivos = gestorArchivos;
    }

    // MENU PRINCIPAL DEL VENDEDOR
    /**
     * Muestra el menu del vendedor usando un Scanner nuevo para leer del teclado.
     * Es preferible usar la version que recibe el Scanner del sistema.
     */
    public void mostrarMenu() {
        mostrarMenu(new Scanner(System.in));
    }

    // VERSION QUE REUTILIZA EL SCANNER DEL SISTEMA
    /**
     * Muestra el menu del vendedor y atiende sus opciones en un ciclo: consultar el historial,
     * consultar los pedidos asignados o cerrar sesion. Si el usuario escribe algo que no es
     * un numero, avisa y vuelve a mostrar el menu.
     *
     * @param scanner scanner del sistema para leer lo que el usuario escribe en la consola
     */
    public void mostrarMenu(Scanner scanner) {

        int opcion = -1;

        do {
            System.out.println("\n==============================");
            System.out.println("     MENU DEL VENDEDOR");
            System.out.println("==============================");

            System.out.println("Vendedor: "
                    + vendedor.getNombreCompleto());

            System.out.println("1. Consultar historial de pedidos");
            // El historial incluye ordenes asignadas y las cuatro marcas de tiempo.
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
    /**
     * Muestra en pantalla todo el historial de pedidos del vendedor, leido de su archivo
     * de historial. Si el archivo no existe, avisa que no hay historial registrado.
     */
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
    /**
     * Muestra en pantalla las lineas del historial del vendedor que corresponden a pedidos
     * asignados (las que contienen "Asignada:" o "ASIGNADO"). Si el archivo no existe
     * o no hay asignaciones, avisa con un mensaje.
     */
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
    /**
     * Obtiene el archivo de historial del vendedor, que se llama "historial_" + nickname
     * del vendedor + ".txt" y esta dentro de la carpeta ArchivosAplicacion.
     *
     * @return el archivo de historial del vendedor
     */
    private File obtenerArchivoHistorial() {

        File carpeta = new File("ArchivosAplicacion");

        return new File(
                carpeta,
                "historial_" + vendedor.getNickname() + ".txt"
        );
    }
}