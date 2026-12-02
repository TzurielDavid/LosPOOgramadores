import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import cine.cartelera.GestorCartelera;
import cine.cartelera.Pelicula;

public class MenuBoletos {

    // Codigos ANSI para decorar en consola
    public static final String RESET = "\u001B[0m";
    public static final String TEXTO_AMARILLO = "\u001B[33m";
    public static final String TEXTO_MORADO_OSCURO = "\u001B[38;5;54m";
    public static final String VERDE = "\u001B[32m";
    public static final String ROJO = "\u001B[31m";

    // atributos de la clase MenuBoletos
    // atributo privado de tipo GestorCartelera
    private GestorCartelera gestorCartelera;
    // atributo privado de tipo double
    private double precioBoleto;

    // Constructor MenuBoletos con parametro de tipo GestorCartelera
    public MenuBoletos(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
        this.precioBoleto = 75.0;
    }

    // obtener metodos y clases para obtener la informacion de la cartelera y el precio del boleto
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

    // verifica si esta vacio, si no lo esta, muestra las peliculas disponibles y permite al cliente seleccionar una pelicula para comprar boletos
    public void realizarCompra(Scanner scanner, Cliente clienteActual) {
        if (gestorCartelera == null) {
            System.out.println("No hay gestor de cartelera disponible.");
            return;
        }

        // Obtiene la lista de peliculas programadas desde el gestor de cartelera
        List<Pelicula> peliculasProgramadas = gestorCartelera.listarPeliculasProgramadas();

        // Ciclo principal para elegir pelicula/funcion o regresar al menu del cliente
        do {
            System.out.println("\n" + TEXTO_AMARILLO + "=== COMPRA DE BOLETOS ===" + RESET);
            String nombreCliente = (clienteActual != null) ? clienteActual.getNombreCompleto() : "Invitado";
            System.out.println("Cliente: " + nombreCliente);

            if (peliculasProgramadas.isEmpty()) {
                System.out.println("No hay funciones disponibles.");
                return;
            }

            for (int i = 0; i < peliculasProgramadas.size(); i++) {
                Pelicula p = peliculasProgramadas.get(i);
                System.out.println((i + 1) + ". " + p.getTitulo() + " - " + p.getGeneros());
            }

            System.out.println(ROJO + "Presiona 0 para regresar al menu del cliente:" + RESET);
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                System.out.println("Regresando al menu del cliente...");
                return;
            }

            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= peliculasProgramadas.size()) {
                    Pelicula peliculaElegida = peliculasProgramadas.get(seleccion - 1);
                    procesarAsientosYPago(scanner, peliculaElegida, nombreCliente);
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

    private void procesarAsientosYPago(Scanner scanner, Pelicula pelicula, String nombreCliente) {
        String[][] asientos = crearMatrizAsientosBase();
        List<String> asientosElegidos = new ArrayList<>();
        mostrarMapaAsientos(asientos, asientosElegidos);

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

        // Solicita cada asiento en formato FilaColumna (ejemplo: A7, B5)
        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.println("Ingresa el asiento #" + (i + 1) + " (ej. A7, B5): ");
                String codigoAsiento = scanner.nextLine().trim().toUpperCase();

                if (asientosElegidos.contains(codigoAsiento)) {
                    System.out.println("Ya seleccionaste ese asiento en esta compra.");
                    continue;
                }

                if (ocuparAsientoSiDisponible(asientos, codigoAsiento)) {
                    asientosElegidos.add(codigoAsiento);
                    // Reimprime el mapa mostrando los elegidos en verde y ocupados previos en rojo
                    mostrarMapaAsientos(asientos, asientosElegidos);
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

        // Genera resumen y clave de boleto
        String claveOrden = "BOL-" + System.currentTimeMillis() % 10000;
        System.out.println("\n" + TEXTO_MORADO_OSCURO + "=== COMPRA EXITOSA ===" + RESET);
        System.out.println("Clave de compra: " + claveOrden);
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Pelicula: " + pelicula.getTitulo());
        System.out.println("Asientos: " + asientosElegidos);
        System.out.println("Total pagado: $" + total);
        System.out.println("\nPresiona ENTER para volver al menu del cliente...");
        scanner.nextLine();
    }

    // matrices de asientos
    private String[][] crearMatrizAsientosBase() {
        String[][] asientos = new String[][]{
            {"A7", "A6", "A5", "A4", "A3", "A2", "A1"},
            {"B9", "B8", "B7", "B6", "B5", "B4", "B3", "B2", "B1"},
            {"C9", "C8", "C7", "C6", "C5", "C4", "C3", "C2", "C1"},
            {"D9", "D8", "D7", "D6", "D5", "D4", "D3", "D2", "D1"},
            {"E9", "E8", "E7", "E6", "E5", "E4", "E3", "E2", "E1"}
        };
        // colocar algunos asientos ya ocupados para mostrar el funcionamiento
        asientos[0][5] = "X"; // A2 ocupado por defecto
        asientos[1][4] = "X"; // B5 ocupado por defecto
        return asientos;
    }

    // crear metodo booleano que recorra la matriz para que si esta ocupado marque con una X
    private boolean ocuparAsientoSiDisponible(String[][] asientos, String codigo) {
        for (int f = 0; f < asientos.length; f++) {
            for (int c = 0; c < asientos[f].length; c++) {
                if (asientos[f][c].equals(codigo)) {
                    asientos[f][c] = "X";
                    return true;
                }
            }
        }
        return false;
    }

    private void mostrarMapaAsientos(String[][] asientos, List<String> seleccionados) {
        System.out.println("========================================================================");
        System.out.println("                             [ PANTALLA ]                               ");
        System.out.println("========================================================================");
        System.out.println("Fila A:            " + formatearLista(asientos[0], seleccionados) + "     \r\n");
        System.out.println("Fila B:       " + formatearLista(asientos[1], seleccionados) + "\r\n");
        System.out.println("Fila C:       " + formatearLista(asientos[2], seleccionados) + "\r\n");
        System.out.println("Fila D:       " + formatearLista(asientos[3], seleccionados) + "\r\n");
        System.out.println("Fila E:       " + formatearLista(asientos[4], seleccionados) + "\r\n");
        System.out.println("------------------------------------------------------------------------");
        System.out.println("  TEXTO = Disponible   " + VERDE + "[VERDE] = Seleccionado" + RESET + "   " + ROJO + "[X] = Ocupado" + RESET);
        System.out.println("=========================================================================");
    }

    // cambia de color al ser seleccionado y si ya esta ocupado lo marca en rojo
    private String formatearLista(String[] fila, List<String> seleccionados) {
        StringBuilder sb = new StringBuilder();
        // crea un ciclo que reimprime los asientos dependiendo del numero de boletos seleccionados
        for (int i = 0; i < fila.length; i++) {
            String estado = fila[i];
            if (estado.equals("X")) {
                if (filaContieneSeleccionadoEnPosicion(fila, i, seleccionados)) {
                    sb.append(VERDE).append("[X]").append(RESET);
                } else {
                    sb.append(ROJO).append("[X]").append(RESET);
                }
            } else {
                sb.append("[").append(estado).append("]");
            }
            if (i < fila.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    private boolean filaContieneSeleccionadoEnPosicion(String[] fila, int indice, List<String> seleccionados) {
        if (fila == null || seleccionados.isEmpty()) {
            return false;
        }
        if (fila.length == 7) {
            int numeroAsiento = 7 - indice;
            return seleccionados.contains("A" + numeroAsiento);
        } else if (fila.length == 9) {
            int numeroAsiento = 9 - indice;
            for (String sel : seleccionados) {
                if (sel.endsWith(String.valueOf(numeroAsiento))) {
                    char filaSel = sel.charAt(0);
                    for (String celda : fila) {
                        if (!celda.equals("X") && celda.startsWith(String.valueOf(filaSel))) {
                            return true;
                        }
                    }
                    if (filaSel == 'B' && indice == 4) {
                        return true;
                    }
                }
            }
        }
        return false;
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
}
