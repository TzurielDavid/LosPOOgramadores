import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
/**
 * Pantalla inicial y menus principales de cada tipo de usuario. La pantalla inicial ofrece el registro de
 * clientes y el ingreso al sistema; el menu del cliente da acceso a la cartelera, la compra de boletos,
 * la dulceria y las notificaciones.
 *
 * @version 1.0
 */
public class MenuPrincipal {

    // Codigos ANSI para decorar en consola
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_ROSA = "\u001B[105m";
    public static final String TEXTO_AZUL = "\u001B[34m";
    public static final String TEXTO_AMARILLO = "\u001B[33m";
    public static final String TEXTO_NARANJA = "\u001B[38;5;208m";
    public static final String TEXTO_MORADO_OSCURO = "\u001B[38;5;54m";
    public static final String TEXTO_ROJO = "\u001B[31m";

    /** Sistema que coordina la aplicacion; registra clientes e inicia sesiones. */
    private SistemaCine sistemaCine;
    /** Menu del administrador. */
    private MenuAdministrador menuAdministrador;
    /** Menu de cartelera y compra de boletos. */
    private MenuBoletos menuBoletos;
    /** Menu de compra en la dulceria. */
    private MenuDulceria menuDulceria;
    /** Menu del vendedor; se crea al iniciar sesion un vendedor. */
    private MenuVendedor menuVendedor;
    /** Unico Scanner del teclado, compartido con el resto de los menus. */
    private Scanner scanner;
    /** Se vuelve true cuando el cliente elige "Salir" para cerrar toda la aplicacion. */
    private boolean salirDelSistema;

    /**
     * Crea el menu principal.
     *
     * @param sistemaCine sistema que coordina la aplicacion
     * @param menuAdministrador menu del administrador
     * @param menuBoletos menu de cartelera y compra de boletos
     * @param menuDulceria menu de compra en la dulceria
     * @param scanner Scanner del teclado que se comparte con los menus
     */
    public MenuPrincipal(SistemaCine sistemaCine, MenuAdministrador menuAdministrador, MenuBoletos menuBoletos, MenuDulceria menuDulceria, Scanner scanner) {
        this.sistemaCine = sistemaCine;
        this.menuAdministrador = menuAdministrador;
        this.menuBoletos = menuBoletos;
        this.menuDulceria = menuDulceria;
        this.scanner = scanner;
        this.salirDelSistema = false;
    }
    /**
     * Muestra la pantalla inicial con las opciones de nuevo registro de cliente e ingreso al sistema.
     * Se repite hasta que el usuario elige salir.
     */
    public void mostrarPantallaInicial() {
        // opcion elegida por el usuario, inicia en -1 para no tomar un valor erroneo
        int opcion = -1;
        do {
            System.out.println("\n" + FONDO_ROSA + " Bienvenido al cine " + RESET);
            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + TEXTO_AZUL + "Nuevo registro de cliente" + RESET);
            System.out.println("2. " + TEXTO_AMARILLO + "Ingreso al sistema" + RESET);
            System.out.println("0. " + TEXTO_ROJO + "Salir" + RESET);
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    sistemaCine.registrarCliente();
                    break;
                case 2:
                    sistemaCine.iniciarSesion();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida. Ingresa uno de los numeros del menu.");
                    break;
            }
        } while (opcion != 0 && !salirDelSistema);
    }
    /**
     * Muestra el menu del cliente y ejecuta la opcion elegida hasta que el cliente cierre sesion o salga.
     *
     * @param cliente cliente que inicio sesion
     */
    public void mostrarMenuCliente(Cliente cliente) {
        // opcion elegida por el usuario, inicia en -1 para no tomar un valor erroneo
        int opcion = -1;
        do {
            System.out.println("\n" + FONDO_ROSA + " Bienvenido al menu del Cliente " + RESET);
            System.out.println("Cliente: " + cliente.getNombreCompleto());
            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + TEXTO_AZUL + "Ver lista de peliculas programadas" + RESET);
            System.out.println("2. " + TEXTO_AMARILLO + "Comprar boletos" + RESET);
            System.out.println("3. " + TEXTO_NARANJA + "Comprar en dulceria" + RESET);
            System.out.println("4. " + TEXTO_MORADO_OSCURO + "Revisar notificaciones" + RESET);
            System.out.println("5. Cerrar sesion");
            System.out.println("0. " + TEXTO_ROJO + "Salir" + RESET);
            opcion = leerOpcion();
            // cada una de las opciones accede a la clase correspondiente
            switch (opcion) {
                case 1:
                    menuBoletos.mostrarCartelera();
                    break;
                case 2:
                    menuBoletos.realizarCompra(cliente);
                    break;
                case 3:
                    menuDulceria.realizarPedido(cliente);
                    break;
                case 4:
                    revisarNotificaciones(cliente);
                    break;
                case 5:
                    // regresa a la pantalla inicial, cerrando la sesion
                    System.out.println("Cerrando sesion...");
                    break;
                case 0:
                    // cierra toda la aplicacion sin detener las ordenes de dulceria que siguen preparandose
                    salirDelSistema = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Ingresa uno de los numeros del menu.");
                    break;
            }
        } while (opcion != 5 && opcion != 0);
    }

    /**
     * Muestra el menu del administrador.
     *
     * @param admin administrador que inicio sesion
     */
    public void mostrarMenuAdministrador(Administrador admin) {
        System.out.println("\n" + FONDO_ROSA + " Bienvenido administrador " + admin.getNombreCompleto() + " " + RESET);
        menuAdministrador.mostrarMenu();
    }
    /**
     * Muestra el menu del vendedor de dulceria. El menu se crea aqui porque necesita al vendedor que inicio sesion.
     *
     * @param vendedor vendedor de dulceria que inicio sesion
     */
    public void mostrarMenuVendedor(VendedorDulceria vendedor) {
        menuVendedor = new MenuVendedor(vendedor, sistemaCine.getGestorArchivos());
        menuVendedor.mostrarMenu();
    }
    /**
     * Lee la opcion numerica que elige el usuario. Si escribe algo que no es un numero, devuelve -1
     * para que el ciclo del menu continue y el programa no se cierre.
     *
     */
    public int leerOpcion() {
        // opcion leida del teclado
        int opcion;
        try {
            opcion = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            // excepcion de tipo InputMismatch, cuando el usuario escribe letras en lugar de un numero
            scanner.nextLine();
            opcion = -1;
        }
        return opcion;
    }
    /**
     * Muestra el submenu de notificaciones del cliente.
     *
     * @param cliente cliente que revisa sus notificaciones
     */
    private void revisarNotificaciones(Cliente cliente) {
        System.out.println("\n" + FONDO_ROSA + " Notificaciones " + RESET);
        System.out.println("A. Revisar ordenes de compra para una funcion");
        System.out.println("B. Revisar notificaciones de dulceria");
        System.out.println(TEXTO_ROJO + "0. Regresar al menu del cliente" + RESET);
        // letra elegida por el usuario
        String eleccion = scanner.nextLine().trim().toUpperCase();
        if (eleccion.equals("A")) {
            System.out.println("Esta opcion estara disponible cuando se guarden las compras de boletos.");
        } else if (eleccion.equals("B")) {
            revisarNotificacionesDulceria(cliente);
        } else if (!eleccion.equals("0")) {
            System.out.println("Opcion invalida.");
        }
    }
    /**
     * Muestra la lista de ordenes de dulceria del cliente y la notificacion de la orden que elija.
     *
     * @param cliente cliente que revisa sus ordenes
     */
    private void revisarNotificacionesDulceria(Cliente cliente) {
        // claves de las ordenes de dulceria del cliente
        List<String> claves = sistemaCine.getGestorNotificaciones().listarOrdenes(cliente);
        if (claves.isEmpty()) {
            System.out.println("Aun no has realizado compras en la dulceria.");
            return;
        }
        while (true) {
            System.out.println("\nTus ordenes de dulceria:");
            for (int i = 0; i < claves.size(); i++) {
                System.out.println((i + 1) + ". " + claves.get(i));
            }
            System.out.println(TEXTO_ROJO + "Presiona 0 para regresar al menu de notificaciones:" + RESET);
            // texto escrito por el usuario
            String entrada = scanner.nextLine().trim();
            try {
                // numero de la orden elegida
                int seleccion = Integer.parseInt(entrada);
                if (seleccion == 0) {
                    return;
                }
                if (seleccion >= 1 && seleccion <= claves.size()) {
                    System.out.println("\n" + sistemaCine.getGestorNotificaciones().consultarNotificacion(claves.get(seleccion - 1)));
                    System.out.println("Presiona ENTER para continuar...");
                    scanner.nextLine();
                } else {
                    System.out.println("Numero fuera de rango.");
                }
            } catch (NumberFormatException e) {
                // excepcion cuando el usuario ingresa texto en lugar de un numero
                System.out.println("Entrada no valida. Escribe un numero o 0 para regresar.");
            }
        }
    }
}
