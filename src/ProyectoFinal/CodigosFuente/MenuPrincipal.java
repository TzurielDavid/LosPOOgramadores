import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private SistemaCine sistemaCine;
    private MenuAdministrador menuAdministrador;
    private MenuBoletos menuBoletos;
    private MenuDulceria menuDulceria;
    private MenuVendedor menuVendedor;
    private CarteleraDisponible carteleraDisponible;
    private Scanner scanner;
    private boolean salirDelSistema;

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

        this.carteleraDisponible = new CarteleraDisponible(
                menuBoletos.getGestorCartelera()
        );
    }

    public void mostrarPantallaInicial() {

        int opcion = -1;

        do {
            System.out.println(
                    "\n" + " Bienvenido al cine "
            );

            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + "Nuevo registro de cliente" );
            System.out.println("2. " + "Ingreso al sistema" );
            System.out.println("0. " + "Salir" );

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

    public void mostrarMenuCliente(Cliente cliente) {

        int opcion = -1;

        do {
            System.out.println(
                    "\n" + " Bienvenido al menu del Cliente "
            );

            System.out.println(
                    "Cliente: " + cliente.getNombreCompleto()
            );

            System.out.println("Selecciona el numero de la opcion:");

            System.out.println("1. " + "Ver lista de peliculas programadas" );

            System.out.println("2. " + "Comprar boletos" );

            System.out.println("3. " + "Comprar en dulceria" );

            System.out.println("4. " + "Revisar notificaciones" );

            System.out.println("5. Cerrar sesion");

            System.out.println("0. " + "Salir" );

            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    menuBoletos.mostrarPeliculasProgramadas(scanner);
                    break;

                case 2:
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

    public void mostrarMenuAdministrador(Administrador admin) {

        System.out.println(
                "\n" + " Bienvenido administrador "
                + admin.getNombreCompleto()
                + " "
        );

        menuAdministrador.mostrar(scanner);
    }

    public void mostrarMenuVendedor(VendedorDulceria vendedor) {

        menuVendedor = new MenuVendedor(
                vendedor,
                sistemaCine.getGestorArchivos()
        );

        menuVendedor.mostrarMenu(scanner);
    }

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

    private void revisarNotificaciones(Cliente cliente) {

        System.out.println(
                "\n" + " Notificaciones "
        );

        System.out.println(
                "A. Revisar ordenes de compra para una funcion"
        );

        System.out.println(
                "B. Revisar notificaciones de dulceria"
        );

        System.out.println(
                "0. Regresar al menu del cliente"
        );

        String eleccion = scanner.nextLine().trim().toUpperCase();

        if (eleccion.equals("A")) {

            revisarNotificacionesBoletos(cliente);

        } else if (eleccion.equals("B")) {

            revisarNotificacionesDulceria(cliente);

        } else if (!eleccion.equals("0")) {

            System.out.println("Opcion invalida.");
        }
    }

    /**
     * Opcion A de las notificaciones: muestra una lista numerada de las funciones para las que el
     * cliente compro boletos y, al elegir una, muestra pelicula, horario, asientos, total y la
     * clave de cada boleto.
     *
     * @param cliente cliente que consulta sus compras
     */
    private void revisarNotificacionesBoletos(Cliente cliente) {

        List<List<String>> compras = sistemaCine
                .getGestorNotificaciones()
                .listarComprasBoletos(cliente);

        if (compras.isEmpty()) {
            System.out.println("Todavia no has comprado boletos.");
            return;
        }

        while (true) {

            System.out.println("\nTus compras de boletos:");

            for (int i = 0; i < compras.size(); i++) {
                String[] campos = compras.get(i).get(0).split("\\s*\\|\\s*");
                System.out.println((i + 1) + ". " + campos[0].replace("Pelicula: ", "")
                        + " | " + campos[1].replace("Fecha: ", "")
                        + " " + campos[2].replace("Hora: ", "")
                        + " | Sala " + campos[3].replace("Sala: ", ""));
            }

            System.out.println("Presiona 0 para regresar al menu de notificaciones:");

            String entrada = scanner.nextLine().trim();

            try {
                int seleccion = Integer.parseInt(entrada);

                if (seleccion == 0) {
                    return;
                }

                if (seleccion >= 1 && seleccion <= compras.size()) {
                    mostrarCompraBoletos(compras.get(seleccion - 1));
                    System.out.println("Presiona ENTER para continuar...");
                    scanner.nextLine();
                } else {
                    System.out.println("Numero fuera de rango.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada no valida. Escribe un numero o 0 para regresar.");
            }
        }
    }

    /**
     * Muestra el detalle de una compra de boletos.
     *
     * @param compra encabezado de la compra seguido de las claves de sus boletos
     */
    private void mostrarCompraBoletos(List<String> compra) {

        String[] campos = compra.get(0).split("\\s*\\|\\s*");
        StringBuilder asientos = new StringBuilder();

        for (int i = 1; i < compra.size(); i++) {
            String clave = compra.get(i);
            if (asientos.length() > 0) {
                asientos.append(", ");
            }
            asientos.append(clave.substring(clave.lastIndexOf(':') + 1));
        }

        System.out.println();
        System.out.println(campos[0]);
        System.out.println("Horario: " + campos[1].replace("Fecha: ", "Fecha ")
                + " " + campos[2].replace("Hora: ", "a las "));
        System.out.println(campos[3]);
        System.out.println("Asientos: " + asientos);
        System.out.println(campos[4]);
        System.out.println("Claves de los boletos:");

        for (int i = 1; i < compra.size(); i++) {
            System.out.println("  " + compra.get(i));
        }
    }

    private void revisarNotificacionesDulceria(Cliente cliente) {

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
                    "Presiona 0 para regresar al menu de notificaciones:"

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