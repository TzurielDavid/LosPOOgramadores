
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Pantalla inicial y menus principales de cada tipo de usuario.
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

    // ATRIBUTOS
    private SistemaCine sistemaCine;
    private MenuAdministrador menuAdministrador;
    private MenuBoletos menuBoletos;
    private MenuDulceria menuDulceria;
    private MenuVendedor menuVendedor;
    private CarteleraDisponible carteleraDisponible;
    private Scanner scanner;
    private boolean salirDelSistema;

    // CONSTRUCTOR
    public MenuPrincipal(
            SistemaCine sistemaCine,
            MenuAdministrador menuAdministrador,
            MenuBoletos menuBoletos,
            MenuDulceria menuDulceria,
            Scanner scanner) {

        this.sistemaCine = sistemaCine;
        this.menuAdministrador = menuAdministrador;
        this.menuBoletos = menuBoletos;
        this.menuDulceria = menuDulceria;
        this.scanner = scanner;
        this.salirDelSistema = false;

        // Reutilizamos el gestor que ya tiene MenuBoletos
        this.carteleraDisponible = new CarteleraDisponible(
                menuBoletos.getGestorCartelera()
        );
    }

    // PANTALLA INICIAL
    public void mostrarPantallaInicial() {

        int opcion = -1;

        do {
            System.out.println(
                    "\n" + FONDO_ROSA
                    + " Bienvenido al cine " + RESET
            );

            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + TEXTO_AZUL
                    + "Nuevo registro de cliente" + RESET);
            System.out.println("2. " + TEXTO_AMARILLO
                    + "Ingreso al sistema" + RESET);
            System.out.println("0. " + TEXTO_ROJO
                    + "Salir" + RESET);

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
                    System.out.println(
                            "Opcion invalida. Ingresa uno de los numeros del menu."
                    );
                    break;
            }

        } while (opcion != 0 && !salirDelSistema);
    }

    // MENU DEL CLIENTE
    public void mostrarMenuCliente(Cliente cliente) {

        int opcion = -1;

        do {
            System.out.println(
                    "\n" + FONDO_ROSA
                    + " Bienvenido al menu del Cliente " + RESET
            );

            System.out.println(
                    "Cliente: " + cliente.getNombreCompleto()
            );

            System.out.println("Selecciona el numero de la opcion:");

            System.out.println("1. " + TEXTO_AZUL
                    + "Ver lista de peliculas programadas" + RESET);

            System.out.println("2. " + TEXTO_AMARILLO
                    + "Comprar boletos" + RESET);

            System.out.println("3. " + TEXTO_NARANJA
                    + "Comprar en dulceria" + RESET);

            System.out.println("4. " + TEXTO_MORADO_OSCURO
                    + "Revisar notificaciones" + RESET);

            System.out.println("5. Cerrar sesion");

            System.out.println("0. " + TEXTO_ROJO
                    + "Salir" + RESET);

            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    // CORREGIDO: mostrar cartelera
                    carteleraDisponible.mostrar(
                            scanner,
                            menuBoletos.getGestorCartelera()
                    );
                    break;

                case 2:
                    // CORREGIDO: realizarCompra requiere Scanner y Cliente
                    menuBoletos.realizarCompra(scanner, cliente);
                    break;

                case 3:
                    menuDulceria.realizarPedido(cliente);
                    break;

                case 4:
                    revisarNotificaciones(cliente);
                    break;

                case 5:
                    System.out.println("Cerrando sesion...");
                    break;

                case 0:
                    // Cierra el menu principal
                    salirDelSistema = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println(
                            "Opcion invalida. Ingresa uno de los numeros del menu."
                    );
                    break;
            }

        } while (opcion != 5 && opcion != 0);
    }

    // MENU DEL ADMINISTRADOR
    public void mostrarMenuAdministrador(Administrador admin) {

        System.out.println(
                "\n" + FONDO_ROSA
                + " Bienvenido administrador "
                + admin.getNombreCompleto()
                + " " + RESET
        );

        // PENDIENTE: verificar el metodo real de MenuAdministrador
        menuAdministrador.mostrar(scanner);
    }

    // MENU DEL VENDEDOR
    public void mostrarMenuVendedor(VendedorDulceria vendedor) {

        // PENDIENTE: crear o revisar MenuVendedor.java
        menuVendedor = new MenuVendedor(
                vendedor,
                sistemaCine.getGestorArchivos()
        );

        menuVendedor.mostrarMenu();
    }

    // LEER OPCION
    public int leerOpcion() {

        int opcion;

        try {
            opcion = scanner.nextInt();
            scanner.nextLine();

        } catch (InputMismatchException e) {

            scanner.nextLine();
            opcion = -1;
        }

        return opcion;
    }

    // NOTIFICACIONES
    private void revisarNotificaciones(Cliente cliente) {

        System.out.println(
                "\n" + FONDO_ROSA + " Notificaciones " + RESET
        );

        System.out.println(
                "A. Revisar ordenes de compra para una funcion"
        );

        System.out.println(
                "B. Revisar notificaciones de dulceria"
        );

        System.out.println(
                TEXTO_ROJO
                + "0. Regresar al menu del cliente" + RESET
        );

        String eleccion = scanner.nextLine().trim().toUpperCase();

        if (eleccion.equals("A")) {

            System.out.println(
                    "Esta opcion estara disponible cuando se guarden las compras de boletos."
            );

        } else if (eleccion.equals("B")) {

            revisarNotificacionesDulceria(cliente);

        } else if (!eleccion.equals("0")) {

            System.out.println("Opcion invalida.");
        }
    }

    // NOTIFICACIONES DE DULCERIA
    private void revisarNotificacionesDulceria(Cliente cliente) {

        // PENDIENTE: comprobar GestorNotificaciones
        List<String> claves = sistemaCine
                .getGestorNotificaciones()
                .listarOrdenes(cliente);

        if (claves.isEmpty()) {

            System.out.println(
                    "Aun no has realizado compras en la dulceria."
            );

            return;
        }

        while (true) {

            System.out.println("\nTus ordenes de dulceria:");

            for (int i = 0; i < claves.size(); i++) {

                System.out.println(
                        (i + 1) + ". " + claves.get(i)
                );
            }

            System.out.println(
                    TEXTO_ROJO
                    + "Presiona 0 para regresar al menu de notificaciones:"
                    + RESET
            );

            String entrada = scanner.nextLine().trim();

            try {

                int seleccion = Integer.parseInt(entrada);

                if (seleccion == 0) {
                    return;
                }

                if (seleccion >= 1 && seleccion <= claves.size()) {

                    String clave = claves.get(seleccion - 1);

                    System.out.println(
                            "\n" + sistemaCine
                                    .getGestorNotificaciones()
                                    .consultarNotificacion(clave)
                    );

                    System.out.println(
                            "Presiona ENTER para continuar..."
                    );

                    scanner.nextLine();

                } else {

                    System.out.println("Numero fuera de rango.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Entrada no valida. Escribe un numero o 0 para regresar."
                );
            }
        }
    }
}

