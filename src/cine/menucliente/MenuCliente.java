import java.util.InputMismatchException;
import java.util.Scanner;
import cine.cartelera.GestorCartelera;

public class MenuCliente {

    // Codigos ANSI para decorar
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_ROSA = "\u001B[105m";
    public static final String TEXTO_AZUL = "\u001B[34m";
    public static final String TEXTO_AMARILLO = "\u001B[33m";
    public static final String TEXTO_NARANJA = "\u001B[38;5;208m";
    public static final String TEXTO_MORADO_OSCURO = "\u001B[38;5;54m";
    public static final String TEXTO_ROJO = "\u001B[31m";

    // Atributos de donde menu cliente va a ir, private para evitar errores
    private CarteleraDisponible carteleraDisponible;
    private GestorCartelera gestorCartelera;
    private MenuBoletos menuBoletos;
    private MenuDulceria menuDulceria;

    // Constructor que recibe los atributos y clases
    public MenuCliente(GestorCartelera gestorCartelera, MenuBoletos menuBoletos,
                       MenuDulceria menuDulceria) {
        this.carteleraDisponible = new CarteleraDisponible();
        this.gestorCartelera = gestorCartelera;
        this.menuBoletos = menuBoletos;
        this.menuDulceria = menuDulceria;
    }

    // metodo mostrar que recibe un scanner y el cliente actual, para mostrar el menu del cliente
    public void mostrar(Scanner scanner, Cliente clienteActual) {
        // Variable para almacenar la opcion elegida por el usuario, inicia en 0 para no recibir un valor erroneo
        int opcion = 0;

        // Ciclo principal del menu del cliente
        do {
            System.out.println("\n" + FONDO_ROSA + " Bienvenido al menu del Cliente " + RESET);
            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + TEXTO_AZUL + "Ver funciones programadas" + RESET);
            System.out.println("2. " + TEXTO_AMARILLO + "Comprar boletos" + RESET);
            System.out.println("3. " + TEXTO_NARANJA + "Comprar en dulceria" + RESET);
            System.out.println("4. " + TEXTO_MORADO_OSCURO + "Revisar notificaciones" + RESET);
            System.out.println("5. Cerrar sesion");
            System.out.println("0. " + TEXTO_ROJO + "Salir" + RESET);

            // Cada una de las opciones accedera a las clases correspondientes
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        // llama al metodo mostrar de la clase CarteleraDisponible, pasando el scanner y el gestorCartelera
                        carteleraDisponible.mostrar(scanner, gestorCartelera);
                        break;
                    case 2:
                        if (menuBoletos != null) {
                            menuBoletos.realizarCompra(scanner, clienteActual);
                        } else {
                            System.out.println("Modulo de boletos no disponible.");
                        }
                        break;
                    case 3:
                        if (menuDulceria != null) {
                            menuDulceria.mostrar();
                        } else {
                            System.out.println("Modulo de dulceria no disponible.");
                        }
                        break;
                    case 4:
                        System.out.println("Revisar notificaciones");
                        break;
                    case 5:
                        // Regresa al primer menu, cerrando la sesion y saliendo del menu del cliente
                        System.out.println("Cerrando sesion...");
                        return;
                    case 0:
                        System.out.println("Salir");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Opcion invalida. Intenta de nuevo.");
                        break;
                }
            } catch (InputMismatchException errorDeTipo) {
                // Excepcion de tipo InputMismatch, cuando el usuario escribe letras en lugar de un numero
                System.out.println("Entrada no valida. Por favor ingresa un numero.");
                scanner.nextLine();
                // se reescribe el valor de opcion a -1 para que el bucle continue y no se cierre el programa
                opcion = -1;
            }
        } while (opcion != 0);
    }
}
