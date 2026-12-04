import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase que maneja la cartelera que ve el cliente en la consola. Permite mostrar las
 * funciones programadas (pelicula, fecha, hora y sala) y comprar boletos para una funcion
 * elegida: el cliente escoge los asientos en el mapa de la sala de esa funcion, se simula
 * el pago y se guardan los asientos ocupados en la cartelera.
 *
 * @version 1.0
 */

public class CarteleraDisponible {


    // Atributos privados de CarteleraDisponible
    /** Gestor que administra la cartelera del cine. */
    private GestorCartelera gestorCartelera;
    /** Precio de cada boleto. */
    private double precioBoleto;

    // Constructor con parametro de tipo GestorCartelera
    /**
     * Metodo constructor que crea una CarteleraDisponible. El precio del boleto empieza
     * en 75.0.
     *
     * @param gestorCartelera gestor que administra la cartelera del cine
     */
    public CarteleraDisponible(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
        this.precioBoleto = 75.0;
    }

    /**
     * Devuelve el gestor de cartelera.
     *
     * @return el gestor de cartelera
     */
    public GestorCartelera getGestorCartelera() {
        return gestorCartelera;
    }

    /**
     * Cambia el gestor de cartelera.
     *
     * @param gestorCartelera nuevo gestor de cartelera
     */
    public void setGestorCartelera(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
    }

    /**
     * Devuelve el precio de cada boleto.
     *
     * @return el precio del boleto
     */
    public double getPrecioBoleto() {
        return precioBoleto;
    }

    /**
     * Cambia el precio de cada boleto.
     *
     * @param precioBoleto nuevo precio del boleto
     */
    public void setPrecioBoleto(double precioBoleto) {
        this.precioBoleto = precioBoleto;
    }

    // Muestra las funciones programadas (pelicula, fecha, hora y sala) y permite elegir una
    /**
     * Muestra las funciones programadas (pelicula, fecha, hora y sala) y deja que el cliente
     * elija una para comprar boletos. Repite la pregunta hasta que elija una funcion valida
     * o escriba 0 para regresar. Si no hay gestor de cartelera o no hay funciones, avisa
     * y regresa. Al elegir una funcion, continua con la seleccion de asientos y el pago.
     *
     * @param scanner scanner compartido para leer lo que el usuario escribe en la consola
     * @param clienteActual cliente que compra los boletos (si es null se muestra como "Invitado")
     */
    public void realizarCompra(Scanner scanner, Cliente clienteActual) {
        if (gestorCartelera == null) {
            System.out.println("No hay gestor de cartelera disponible.");
            return;
        }

        List<Funcion> funcionesProgramadas = gestorCartelera.listarFuncionesProgramadas();

        // Ciclo principal para elegir funcion o regresar al menu del cliente
        do {
            System.out.println("\n" + "=== COMPRA DE BOLETOS ===" );
            String nombreCliente = (clienteActual != null) ? clienteActual.getNombreCompleto() : "Invitado";
            System.out.println("Cliente: " + nombreCliente);

            if (funcionesProgramadas.isEmpty()) {
                System.out.println("No hay funciones disponibles.");
                return;
            }

            for (int i = 0; i < funcionesProgramadas.size(); i++) {
                Funcion f = funcionesProgramadas.get(i);
                String tituloPelicula = (f.getPelicula() != null) ? f.getPelicula().getTitulo() : "Sin titulo";
                String generosPelicula = (f.getPelicula() != null) ? f.getPelicula().getGeneros() : "";
                String nombreSala = (f.getSala() != null) ? f.getSala().getNombre() : "Sin sala";

                System.out.println((i + 1) + ". " + tituloPelicula
                        + " (" + generosPelicula + ")"
                        + " | Fecha: " + f.getFecha()
                        + " | Hora: " + f.getHora()
                        + " | Sala: " + nombreSala);
            }

            System.out.println("Presiona 0 para regresar al menu del cliente:" );
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                System.out.println("Regresando al menu del cliente...");
                return;
            }

            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= funcionesProgramadas.size()) {
                    Funcion funcionElegida = funcionesProgramadas.get(seleccion - 1);
                    procesarAsientosYPago(scanner, funcionElegida, nombreCliente);
                    return;
                } else {
                    System.out.println("Numero fuera de rango.");
                }
            } catch (NumberFormatException errorDeFormato) {
                // Excepcion cuando el usuario ingresa texto en lugar de un numero
                System.out.println("Entrada no valida. Escribe un numero o 0 para regresar.");
            }
        } while (true);
    }

    /**
     * Atiende la compra de la funcion elegida: muestra el mapa de la sala, pregunta cuantos
     * boletos quiere el cliente (de 1 a 10), le pide el codigo de cada asiento (por ejemplo
     * A1 o B3) y lo ocupa en la sala de la funcion, calcula el total, simula el pago, guarda
     * los cambios de asientos en la cartelera y muestra el resumen con una clave generada.
     * Si la funcion no tiene sala o la sala no tiene asientos, avisa y regresa.
     *
     * @param scanner scanner compartido para leer lo que el usuario escribe en la consola
     * @param funcion funcion elegida por el cliente
     * @param nombreCliente nombre completo del cliente, o "Invitado"
     */
    private void procesarAsientosYPago(Scanner scanner, Funcion funcion, String nombreCliente) {
        if (funcion == null || funcion.getSala() == null) {
            System.out.println("La funcion seleccionada no tiene una sala asignada.");
            return;
        }

        Sala sala = funcion.getSala();
        String[][] asientos = sala.getAsientos();

        if (asientos == null || asientos.length == 0) {
            System.out.println("No hay asientos configurados para esta sala.");
            return;
        }

        List<String> asientosElegidos = new ArrayList<>();
        mostrarMapaAsientos(sala.getNombre(), asientos, asientosElegidos);

        int cantidad = 0;
        // Solicita y valida cuantos boletos desea comprar el cliente
        while (true) {
            System.out.println("Cuantos boletos deseas comprar? (0 para cancelar): ");
            String entradaCantidad = scanner.nextLine().trim();
            if (entradaCantidad.equals("0")) {
                System.out.println("Compra cancelada.");
                return;
            }
            try {
                cantidad = Integer.parseInt(entradaCantidad);
                if (cantidad > 0 && cantidad <= 10) {
                    break;
                } else {
                    System.out.println("Ingresa una cantidad entre 1 y 10.");
                }
            } catch (NumberFormatException errorDeFormato) {
                System.out.println("Entrada no valida. Escribe un numero entero.");
            }
        }

        // Solicita cada asiento en formato FilaColumna (ejemplo: A1, B3) y lo ocupa en la sala
        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.println("Ingresa el asiento #" + (i + 1) + " (ej. A1, B3): ");
                String codigoAsiento = scanner.nextLine().trim().toUpperCase();

                if (asientosElegidos.contains(codigoAsiento)) {
                    System.out.println("Ya seleccionaste ese asiento en esta compra.");
                    continue;
                }

                if (sala.ocuparAsiento(codigoAsiento)) {
                    asientosElegidos.add(codigoAsiento);
                    // Reimprime el mapa mostrando los elegidos en verde y ocupados previos en rojo
                    mostrarMapaAsientos(sala.getNombre(), sala.getAsientos(), asientosElegidos);
                    break;
                } else {
                    System.out.println("Asiento invalido o ya ocupado. Intenta con otro.");
                }
            }
        }

        double total = cantidad * precioBoleto;
        System.out.println("\nTotal a pagar: $" + total);
        System.out.println("Presiona ENTER para confirmar y procesar el pago...");
        scanner.nextLine();

        simularPagoConHilos();

        // Guarda los cambios de asientos actualizados en la cartelera
        gestorCartelera.guardarCambiosFunciones();

        // Genera resumen y clave de compra
        String idFuncion = (funcion.getIdentificador() != null) ? funcion.getIdentificador() : "FUNCION";
        String claveOrden = "BOL-" + idFuncion + "-" + (System.currentTimeMillis() % 10000);

        System.out.println("\n" + "=== COMPRA EXITOSA ===" );
        System.out.println("Clave de compra: " + claveOrden);
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Pelicula: " + funcion.getPelicula().getTitulo());
        System.out.println("Fecha y hora: " + funcion.getFecha() + " " + funcion.getHora());
        System.out.println("Sala: " + sala.getNombre());
        System.out.println("Asientos: " + asientosElegidos);
        System.out.println("Total pagado: $" + total);
        System.out.println("\nPresiona ENTER para volver al menu del cliente...");
        scanner.nextLine();
    }

    /**
     * Muestra en pantalla el mapa de asientos de una sala, con la pantalla arriba, una fila
     * por letra y una leyenda: [numero] disponible, [*] seleccionado y [X] ocupado.
     *
     * @param nombreSala nombre de la sala que se muestra
     * @param asientos matriz de asientos de la sala
     * @param seleccionados codigos de los asientos que el cliente ya eligio en esta compra
     */
    private void mostrarMapaAsientos(String nombreSala, String[][] asientos, List<String> seleccionados) {
        System.out.println("========================================================================");
        System.out.println("                 [ PANTALLA - SALA " + nombreSala + " ]                 ");
        System.out.println("========================================================================");

        for (int f = 0; f < asientos.length; f++) {
            char letraFila = (char) ('A' + f);
            System.out.println("Fila " + letraFila + ": " + formatearFila(f, asientos[f], seleccionados));
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.println("  [numero] = Disponible   [*] = Seleccionado   [X] = Ocupado");
        System.out.println("========================================================================");
    }

    /**
     * Convierte una fila de asientos en un texto para mostrar en pantalla. Los asientos
     * disponibles se muestran con su codigo, los que el cliente selecciono con [*]
     * y los ya ocupados con [X]. El codigo original de cada asiento se calcula con la letra
     * de su fila y su posicion (A1, A2...) para reconocer los seleccionados.
     *
     * @param indiceFila posicion de la fila en la matriz (0 para la fila A)
     * @param fila fila de la matriz de asientos
     * @param seleccionados codigos de los asientos que el cliente ya eligio en esta compra
     * @return el texto de la fila listo para imprimirse
     */
    private String formatearFila(int indiceFila, String[] fila, List<String> seleccionados) {
        StringBuilder sb = new StringBuilder();
        char letraFila = (char) ('A' + indiceFila);

        for (int c = 0; c < fila.length; c++) {
            String estado = fila[c];
            String codigoOriginal = "" + letraFila + (c + 1);

            if ("X".equalsIgnoreCase(estado)) {
                if (seleccionados.contains(codigoOriginal)) {
                    sb.append("[*]");
                } else {
                    sb.append("[X]");
                }
            } else {
                sb.append("[").append(estado).append("]");
            }

            if (c < fila.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    // ----------CREACION DE HILOS PARA EL PROCESO DE PAGO, SIMULANDO UN CARGADO DE PAGOS CON BARRA DE PROGRESO-----------
    /**
     * Simula el pago de los boletos. Lanza un hilo que espera 600 milisegundos mientras
     * el hilo principal imprime una barra de progreso de 10 bloques, y espera a que el hilo
     * termine antes de continuar.
     */
    private void simularPagoConHilos() {
        Thread hiloCargo = new Thread(() -> {
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        hiloCargo.start();

        System.out.print("Procesando pago: ");
        for (int paso = 1; paso <= 10; paso++) {
            System.out.print("■");
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(" 100%");

        try {
            hiloCargo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    /**
     * Muestra en pantalla la cartelera disponible: la pelicula, fecha, hora y sala de cada
     * funcion programada. Si no hay gestor de cartelera o no hay funciones, avisa con un
     * mensaje. Solo muestra la informacion; para comprar se usa realizarCompra.
     *
     * @param scanner scanner compartido para leer del teclado (en este metodo no se usa)
     * @param gestorCartelera gestor del que se toman las funciones programadas
     */
    public void mostrar(Scanner scanner, GestorCartelera gestorCartelera) {

        if (gestorCartelera == null) {
            System.out.println("Cartelera no disponible.");
            return;
        }

        java.util.List<Funcion> funciones =
                gestorCartelera.listarFuncionesProgramadas();

        System.out.println("\n=== CARTELERA DISPONIBLE ===");

        if (funciones == null || funciones.isEmpty()) {
            System.out.println("No hay funciones programadas.");
            return;
        }

        for (Funcion funcion : funciones) {
            System.out.println("-------------------------");
            System.out.println("Pelicula: " + funcion.getPelicula().getTitulo());
            System.out.println("Fecha: " + funcion.getFecha());
            System.out.println("Hora: " + funcion.getHora());
            System.out.println("Sala: " + funcion.getSala().getNombre());
        }
    }

}