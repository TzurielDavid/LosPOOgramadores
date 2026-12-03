
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Map;

public class MenuDulceria {

    private GestorPagos gestorPagos;
    private Scanner scanner;
    private Map<String, Float> catalogoPrecios;

    public MenuDulceria(GestorPagos gestorPagos, Map<String, Float> catalogoPrecios) {
        this.gestorPagos = gestorPagos;
        this.catalogoPrecios = catalogoPrecios;
        this.scanner = new Scanner(System.in);
    }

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

    public void mostrarProductos() {
        System.out.println("\n******Productos******");

        System.out.println("\nPALOMITAS");
        System.out.println("Sabores: Mantequilla, Queso y Jalapeño");
        System.out.println("Grande: $" + catalogoPrecios.get("PALOMITAS_GRANDE"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("PALOMITAS_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("PALOMITAS_MEGA"));

        System.out.println("\nREFRESCOS");
        System.out.println("Sabores: Cola, Cola-Light, Naranja, Manzana y Toronja");
        System.out.println("Grande: $" + catalogoPrecios.get("REFRESCO_GRANDE"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("REFRESCO_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("REFRESCO_MEGA"));

        System.out.println("\nNACHOS");
        System.out.println("Personal: $" + catalogoPrecios.get("NACHOS_PERSONAL"));
        System.out.println("Jumbo: $" + catalogoPrecios.get("NACHOS_JUMBO"));
        System.out.println("Mega: $" + catalogoPrecios.get("NACHOS_MEGA"));
    }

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

    public void mostrarResumen(OrdenDulceria orden) {
        System.out.println("\n" + orden.getResumen());
    }

    // METODOS AUXILIARES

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

        gestorPagos.realizarPago(orden);

        // Pendiente de integrar:
        // Guardado de la orden.
        // Notificacion al cliente.
        // Preparacion del pedido.
    }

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

    private Nachos elegirNachos() {

        System.out.println("\nElige el tamaño de los nachos:");
        String tamano = elegirTamano(true);

        float precio = obtenerPrecio("NACHOS_" + tamano);

        return new Nachos(tamano, precio);
    }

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

            System.out.println("1) Grande");
            System.out.println("2) Jumbo");
            System.out.println("3) Mega");

            int opcion = leerNumero(1, 3);

            switch (opcion) {
                case 1:
                    return "GRANDE";
                case 2:
                    return "JUMBO";
                default:
                    return "MEGA";
            }
        }
    }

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



