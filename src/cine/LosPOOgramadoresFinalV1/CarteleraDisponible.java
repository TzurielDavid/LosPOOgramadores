import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarteleraDisponible {

    // Codigos ANSI para decorar en consola
    public static final String RESET = "\u001B[0m";
    public static final String TEXTO_AMARILLO = "\u001B[33m";
    public static final String TEXTO_MORADO_OSCURO = "\u001B[38;5;54m";
    public static final String VERDE = "\u001B[32m";
    public static final String ROJO = "\u001B[31m";

    // Atributos privados de CarteleraDisponible
    private GestorCartelera gestorCartelera;
    private double precioBoleto;

    // Constructor con parametro de tipo GestorCartelera
    public CarteleraDisponible(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
        this.precioBoleto = 75.0;
    }

    public GestorCartelera getGestorCartelera() {
        return gestorCartelera;
    }

    public void setGestorCartelera(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
    }

    public double getPrecioBoleto() {
        return precioBoleto;
    }

    public void setPrecioBoleto(double precioBoleto) {
        this.precioBoleto = precioBoleto;
    }

    // Muestra las funciones programadas (pelicula, fecha, hora y sala) y permite elegir una
    public void realizarCompra(Scanner scanner, Cliente clienteActual) {
        if (gestorCartelera == null) {
            System.out.println("No hay gestor de cartelera disponible.");
            return;
        }

        List<Funcion> funcionesProgramadas = gestorCartelera.listarFuncionesProgramadas();

        // Ciclo principal para elegir funcion o regresar al menu del cliente
        do {
            System.out.println("\n" + TEXTO_AMARILLO + "=== COMPRA DE BOLETOS ===" + RESET);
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

            System.out.println(ROJO + "Presiona 0 para regresar al menu del cliente:" + RESET);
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

        System.out.println("\n" + TEXTO_MORADO_OSCURO + "=== COMPRA EXITOSA ===" + RESET);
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

    private void mostrarMapaAsientos(String nombreSala, String[][] asientos, List<String> seleccionados) {
        System.out.println("========================================================================");
        System.out.println("                 [ PANTALLA - SALA " + nombreSala + " ]                 ");
        System.out.println("========================================================================");

        for (int f = 0; f < asientos.length; f++) {
            char letraFila = (char) ('A' + f);
            System.out.println("Fila " + letraFila + ": " + formatearFila(f, asientos[f], seleccionados));
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.println("  TEXTO = Disponible   " + VERDE + "[VERDE] = Seleccionado" + RESET + "   " + ROJO + "[X] = Ocupado" + RESET);
        System.out.println("========================================================================");
    }

    private String formatearFila(int indiceFila, String[] fila, List<String> seleccionados) {
        StringBuilder sb = new StringBuilder();
        char letraFila = (char) ('A' + indiceFila);

        for (int c = 0; c < fila.length; c++) {
            String estado = fila[c];
            String codigoOriginal = "" + letraFila + (c + 1);

            if ("X".equalsIgnoreCase(estado)) {
                if (seleccionados.contains(codigoOriginal)) {
                    sb.append(VERDE).append("[X]").append(RESET);
                } else {
                    sb.append(ROJO).append("[X]").append(RESET);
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
