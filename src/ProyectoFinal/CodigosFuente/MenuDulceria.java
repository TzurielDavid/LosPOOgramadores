import java.util.Scanner;
import java.util.ArrayList;
import java.util.Map;

/**
 * Clase que maneja el menu de la dulceria del cine en la consola. Muestra los combos y
 * productos disponibles, deja que el cliente arme su pedido (combo u orden personalizada),
 * y manda la orden a cobrar con el GestorPagos. Los precios se toman de un catalogo.
 *
 * @version 1.0
 */

public class MenuDulceria {

    /** Gestor que se encarga de realizar el pago de las ordenes. */
    private GestorPagos gestorPagos;
    /** Scanner para leer lo que el usuario escribe en la consola. */
    private Scanner scanner;
    /** Catalogo de precios; la clave tiene el formato PRODUCTO_TAMANO (por ejemplo PALOMITAS_JUMBO). */
    private Map<String, Float> catalogoPrecios;
    private GestorUsuarios gestorUsuarios;
    private GestorNotificaciones gestorNotificaciones;
    private int siguienteVendedor = 0;

    /**
     * Metodo constructor que crea un MenuDulceria.
     *
     * @param gestorPagos gestor que realiza el pago de las ordenes
     * @param catalogoPrecios catalogo con los precios de los productos
     */
    public MenuDulceria(GestorPagos gestorPagos, Map<String, Float> catalogoPrecios) {
        this.gestorPagos = gestorPagos;
        this.catalogoPrecios = catalogoPrecios;
        this.scanner = new Scanner(System.in);
    }
    /** Constructor integrado; comparte la entrada con el menu principal. */
    public MenuDulceria(GestorPagos pagos, Map<String, Float> precios,
            GestorUsuarios usuarios, GestorNotificaciones notificaciones, Scanner entrada) {
        this.gestorPagos = pagos;
        this.catalogoPrecios = precios;
        this.gestorUsuarios = usuarios;
        this.gestorNotificaciones = notificaciones;
        this.scanner = entrada;
    }

    /**
     * Muestra en pantalla el menu principal de la dulceria con los combos y las demas opciones.
     */
    public void mostrarMenu() {
        System.out.println("\n******Bienvenido a la Dulceria******\n");
        System.out.println("Seleccione una opcion:");
        System.out.println("A) Combo 'amix': Palomitas y dos refrescos tamaño jumbo");
        System.out.println("B) Combo 'nachos': Palomitas, dos refrescos y nachos tamaño jumbo");
        System.out.println("C) Combo 'buen trio': Palomitas, tres refrescos y nachos tamaño mega");
        System.out.println("D) Combo 'que me ves': Palomitas, un refresco y nachos jumbo");
        System.out.println("E) Orden personalizada");
        System.out.println("F) Volver al menu principal");
    }

    /**
     * Muestra en pantalla los productos de la dulceria con sus sabores, tamanos y precios
     * tomados del catalogo.
     */
    public void mostrarProductos() {
        System.out.println("\n******Productos******");

        System.out.println("\nPALOMITAS");
        System.out.println("Sabores: Mantequilla, Queso y Jalapeño");
        System.out.println("Mediano: $" + catalogoPrecios.get("PALOMITAS_MEDIANO"));
        System.out.println("Grande: $" + catalogoPrecios.get("PALOMITAS_GRANDE"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("PALOMITAS_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("PALOMITAS_MEGA"));

        System.out.println("\nREFRESCOS");
        System.out.println("Sabores: Cola, Cola-Light, Naranja, Manzana y Toronja");
        System.out.println("Mediano: $" + catalogoPrecios.get("REFRESCO_MEDIANO"));
        System.out.println("Grande: $" + catalogoPrecios.get("REFRESCO_GRANDE"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("REFRESCO_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("REFRESCO_MEGA"));

        System.out.println("\nNACHOS");
        System.out.println("Personal: $" + catalogoPrecios.get("NACHOS_PERSONAL"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("NACHOS_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("NACHOS_MEGA"));
    }

    /**
     * Muestra en pantalla la lista de sabores disponibles de palomitas y refrescos.
     */
    public void solicitarSabores() {
        System.out.println("\n******Sabores disponibles******");

        System.out.println("\nPalomitas:");
        System.out.println("1) Mantequilla");
        System.out.println("2) Queso");
        System.out.println("3) Jalapeño");

        System.out.println("\nRefrescos:");
        System.out.println("1) Cola");
        System.out.println("2) Cola-Light");
        System.out.println("3) Naranja");
        System.out.println("4) Manzana");
        System.out.println("5) Toronja");
    }

    /**
     * Crea el combo que el cliente eligio (A, B, C o D). Le pide al usuario el sabor y tamano
     * de las palomitas y de cada refresco; los nachos y el tamano de los refrescos del combo A
     * ya vienen fijos segun el combo.
     *
     * @param opcion letra del combo elegido (A, B, C o D)
     * @return el combo armado, o null si la opcion no es valida
     */
    public Combo crearCombo(String opcion) {

        ArrayList<Producto> productos = new ArrayList<>();

        String nombre = "";
        int cantidadRefrescos = 0;
        String tamanoNachos = "";

        switch (opcion.toUpperCase()) {

            case "A":
                nombre = "Amix";
                cantidadRefrescos = 2;
                break;

            case "B":
                nombre = "Nachos";
                cantidadRefrescos = 2;
                tamanoNachos = "JUMBO";
                break;

            case "C":
                nombre = "Buen Trio";
                cantidadRefrescos = 3;
                tamanoNachos = "MEGA";
                break;

            case "D":
                nombre = "Que Me Ves";
                cantidadRefrescos = 1;
                tamanoNachos = "JUMBO";
                break;

            default:
                System.out.println("Combo no valido.");
                return null;
        }

        System.out.println("\nSelecciona las palomitas:");
        productos.add(elegirPalomitas());

        for (int i = 0; i < cantidadRefrescos; i++) {

            System.out.println("\nRefresco " + (i + 1));

            if (opcion.equalsIgnoreCase("A")) {
                productos.add(elegirRefresco("JUMBO"));
            } else {
                productos.add(elegirRefresco(null));
            }
        }

        if (!tamanoNachos.isEmpty()) {
            float precio = obtenerPrecio("NACHOS_" + tamanoNachos);
            productos.add(new Nachos(tamanoNachos, precio));
        }

        return new Combo(nombre, productos);
    }

    /**
     * Crea una orden personalizada. Deja que el cliente agregue palomitas, refrescos y nachos
     * las veces que quiera, hasta que elija finalizar la orden.
     *
     * @param cliente cliente que hace la orden
     * @return la orden creada, o null si no se selecciono ningun producto
     */
    public OrdenDulceria crearOrdenPersonalizada(Cliente cliente) {

        ArrayList<Producto> productos = new ArrayList<>();
        String opcion;

        do {
            System.out.println("\n******Orden personalizada******");
            System.out.println("Seleccione un producto:");
            System.out.println("1) Palomitas");
            System.out.println("2) Refresco");
            System.out.println("3) Nachos");
            System.out.println("4) Finalizar orden");

            System.out.print("Opcion: ");
            opcion = scanner.nextLine().trim();

            switch (opcion) {

                case "1":
                    productos.add(elegirPalomitas());
                    System.out.println("Palomitas agregadas.");
                    break;

                case "2":
                    productos.add(elegirRefresco(null));
                    System.out.println("Refresco agregado.");
                    break;

                case "3":
                    productos.add(elegirNachos());
                    System.out.println("Nachos agregados.");
                    break;

                case "4":
                    System.out.println("Finalizando orden...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (!opcion.equals("4"));

        if (productos.isEmpty()) {
            System.out.println("No se seleccionaron productos.");
            return null;
        }

        return new OrdenDulceria(cliente, productos, null);
    }

    /**
     * Muestra el menu de la dulceria y atiende las opciones del cliente en un ciclo: arma el
     * combo o la orden personalizada y la manda a cobrar, hasta que el cliente elige volver
     * al menu principal. Si ocurre un error, imprime el mensaje y sigue mostrando el menu.
     *
     * @param cliente cliente que hace el pedido
     */
    public void realizarPedido(Cliente cliente) {

        if (cliente == null) {
            System.out.println("Error: Cliente no valido.");
            return;
        }

        String opcion;

        do {
            mostrarMenu();

            System.out.print("\nOpcion: ");
            opcion = scanner.nextLine().trim().toUpperCase();

            try {

                switch (opcion) {

                    case "A":
                    case "B":
                    case "C":
                    case "D":

                        Combo combo = crearCombo(opcion);

                        if (combo != null) {

                            OrdenDulceria orden = new OrdenDulceria(
                                    cliente,
                                    new ArrayList<Producto>(),
                                    combo
                            );

                            cobrarOrden(orden);
                        }
                        break;

                    case "E":

                        mostrarProductos();

                        OrdenDulceria ordenPersonalizada =
                                crearOrdenPersonalizada(cliente);

                        if (ordenPersonalizada != null) {
                            cobrarOrden(ordenPersonalizada);
                        }
                        break;

                    case "F":
                        System.out.println("Volviendo al menu principal...");
                        break;

                    default:
                        System.out.println("Opcion no valida. Intente de nuevo.");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }

        } while (!opcion.equals("F"));
    }

    /**
     * Muestra en pantalla el resumen de una orden.
     *
     * @param orden orden de la que se muestra el resumen
     */
    public void mostrarResumen(OrdenDulceria orden) {
        System.out.println("\n" + orden.getResumen());
    }

    // METODOS AUXILIARES

    /**
     * Muestra el resumen y el total de la orden, pide al cliente que confirme la compra y,
     * si confirma, realiza el pago con el GestorPagos.
     *
     * @param orden orden que se va a cobrar
     */
    private void cobrarOrden(OrdenDulceria orden) {

        mostrarResumen(orden);

        System.out.println("\nTotal a pagar: $" + orden.getTotal());
        System.out.println("¿Desea confirmar su compra?");
        System.out.println("1) Si");
        System.out.println("2) No");

        int opcion = leerNumero(1, 2);

        if (opcion == 2) {
            System.out.println("Compra cancelada.");
            return;
        }

        if (gestorUsuarios == null || gestorNotificaciones == null) {
            System.out.println("El modulo de preparacion no esta configurado.");
            return;
        }
        java.util.List<VendedorDulceria> vendedores = gestorUsuarios.obtenerVendedores();
        if (vendedores.isEmpty()) {
            System.out.println("No hay vendedores registrados. Solicita al administrador dar de alta uno.");
            return;
        }
        if (!gestorPagos.realizarPago(orden)) {
            System.out.println("No se pudo completar el pago.");
            return;
        }
        if (!gestorNotificaciones.registrarOrden(orden)) {
            System.out.println("No se pudo registrar la orden. Contacta a administracion.");
            return;
        }
        VendedorDulceria vendedor = vendedores.get(siguienteVendedor % vendedores.size());
        siguienteVendedor++;
        new HiloOrdenDulceria(orden, vendedor, gestorNotificaciones).start();
        System.out.println("Revisa la sección de notificaciones para saber cuando tu orden de dulcería esté lista");
        System.out.println("Presiona ENTER para volver al menu del cliente...");
        scanner.nextLine();
    }

    /**
     * Le pide al usuario el tamano y el sabor de unas palomitas y las crea con el precio
     * del catalogo.
     *
     * @return las palomitas elegidas
     */
    private Palomitas elegirPalomitas() {

        System.out.println("\nElige el tamaño de las palomitas:");
        String tamano = elegirTamano(false);

        System.out.println("\nElige el sabor:");
        System.out.println("1) Mantequilla");
        System.out.println("2) Queso");
        System.out.println("3) Jalapeño");

        int opcion = leerNumero(1, 3);
        String sabor = "";

        switch (opcion) {

            case 1:
                sabor = "Mantequilla";
                break;

            case 2:
                sabor = "Queso";
                break;

            case 3:
                sabor = "Jalapeño";
                break;
        }

        float precio = obtenerPrecio("PALOMITAS_" + tamano);

        return new Palomitas(tamano, precio, sabor);
    }

    /**
     * Le pide al usuario el sabor (y el tamano, si no viene fijo) de un refresco y lo crea
     * con el precio del catalogo.
     *
     * @param tamanoFijo tamano ya definido del refresco (por ejemplo en un combo), o null
     *                   para que el usuario lo elija
     * @return el refresco elegido
     */
    private Refresco elegirRefresco(String tamanoFijo) {

        String tamano = tamanoFijo;

        if (tamano == null) {
            System.out.println("\nElige el tamaño del refresco:");
            tamano = elegirTamano(false);
        } else {
            System.out.println("\nRefresco tamaño " + tamano);
        }

        System.out.println("\nElige el sabor:");
        System.out.println("1) Cola");
        System.out.println("2) Cola-Light");
        System.out.println("3) Naranja");
        System.out.println("4) Manzana");
        System.out.println("5) Toronja");

        int opcion = leerNumero(1, 5);
        String sabor = "";

        switch (opcion) {

            case 1:
                sabor = "Cola";
                break;

            case 2:
                sabor = "Cola-Light";
                break;

            case 3:
                sabor = "Naranja";
                break;

            case 4:
                sabor = "Manzana";
                break;

            case 5:
                sabor = "Toronja";
                break;
        }

        float precio = obtenerPrecio("REFRESCO_" + tamano);

        return new Refresco(tamano, precio, sabor);
    }

    /**
     * Le pide al usuario el tamano de unos nachos y los crea con el precio del catalogo.
     *
     * @return los nachos elegidos
     */
    private Nachos elegirNachos() {

        System.out.println("\nElige el tamaño de los nachos:");
        String tamano = elegirTamano(true);

        float precio = obtenerPrecio("NACHOS_" + tamano);

        return new Nachos(tamano, precio);
    }

    /**
     * Muestra los tamanos disponibles y le pide al usuario que elija uno. Los nachos tienen
     * tamano Personal, Jumbo o Mega; los demas productos, Grande, Jumbo o Mega.
     *
     * @param esNachos true si el tamano es para nachos, false para palomitas o refrescos
     * @return el tamano elegido en mayusculas (PERSONAL, GRANDE, JUMBO o MEGA)
     */
    private String elegirTamano(boolean esNachos) {

        if (esNachos) {

            System.out.println("1) Personal");
            System.out.println("2) Jumbo");
            System.out.println("3) Mega");

            int opcion = leerNumero(1, 3);

            switch (opcion) {
                case 1:
                    return "PERSONAL";
                case 2:
                    return "JUMBO";
                default:
                    return "MEGA";
            }

        } else {

            System.out.println("1) Mediano");
            System.out.println("2) Grande");
            System.out.println("3) Jumbo");
            System.out.println("4) Mega");

            int opcion = leerNumero(1, 4);

            switch (opcion) {
                case 1: return "MEDIANO";
                case 2: return "GRANDE";
                case 3: return "JUMBO";
                default: return "MEGA";
            }
        }
    }

    /**
     * Lee un numero entero que escribe el usuario. Repite la pregunta hasta que el valor
     * sea un numero valido dentro del rango.
     *
     * @param minimo valor minimo aceptado
     * @param maximo valor maximo aceptado
     * @return el numero elegido, entre minimo y maximo
     */
    private int leerNumero(int minimo, int maximo) {

        while (true) {

            System.out.print("Opcion: ");

            try {
                String entrada = scanner.nextLine().trim();
                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.println("Opcion fuera de rango.");

            } catch (Exception e) {
                System.out.println("Entrada no valida. Intente de nuevo.");
            }
        }
    }

    /**
     * Busca el precio de un producto en el catalogo.
     *
     * @param clave clave del producto en el catalogo (por ejemplo NACHOS_MEGA)
     * @return el precio del producto
     * @throws IllegalArgumentException si la clave no existe en el catalogo
     */
    private float obtenerPrecio(String clave) {

        Float precio = catalogoPrecios.get(clave);

        if (precio == null) {
            throw new IllegalArgumentException(
                    "No se encontro el precio de " + clave
            );
        }

        return precio;
    }
}