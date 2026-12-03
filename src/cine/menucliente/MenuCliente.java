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
    public static final String TEXTO_ROJO = "\u001B[31m";

    // Atributos privados de las clases con las que colabora MenuCliente
    private CarteleraDisponible carteleraDisponible;
    private GestorCartelera gestorCartelera;
    private MenuBoletos menuBoletos;
    private MenuDulceria menuDulceria;

    // Constructor que recibe las dependencias del sistema
    public MenuCliente(GestorCartelera gestorCartelera, MenuBoletos menuBoletos,
                       MenuDulceria menuDulceria) {
        this.carteleraDisponible = new CarteleraDisponible();
        this.gestorCartelera = gestorCartelera;
        this.menuBoletos = menuBoletos;
        this.menuDulceria = menuDulceria;
    }

    public GestorCartelera getGestorCartelera() {
        return gestorCartelera;
    }

    public void setGestorCartelera(GestorCartelera gestorCartelera) {
        this.gestorCartelera = gestorCartelera;
    }

    public MenuBoletos getMenuBoletos() {
        return menuBoletos;
    }

    public void setMenuBoletos(MenuBoletos menuBoletos) {
        this.menuBoletos = menuBoletos;
    }

    public MenuDulceria getMenuDulceria() {
        return menuDulceria;
    }

    public void setMenuDulceria(MenuDulceria menuDulceria) {
        this.menuDulceria = menuDulceria;
    }

    // Metodo mostrar que recibe el Scanner y el cliente que inicio sesion
    public void mostrar(Scanner scanner, Cliente clienteActual) {
        int opcion = 0;

        // Ciclo principal del menu del cliente
        do {
            System.out.println("\n" + FONDO_ROSA + " Bienvenido al menu del Cliente " + RESET);
            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + TEXTO_AZUL + "Ver funciones programadas" + RESET);
            System.out.println("2. " + TEXTO_AMARILLO + "Comprar boletos" + RESET);
            System.out.println("3. " + TEXTO_NARANJA + "Comprar en dulceria" + RESET);
            System.out.println("4. Cerrar sesion");
            System.out.println("0. " + TEXTO_ROJO + "Salir" + RESET);

            try {
                opcion = scanner.nextInt();
                // Limpia el salto de linea pendiente para que nextLine() en los submenus no falle
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        if (carteleraDisponible != null) {
                            carteleraDisponible.mostrar(scanner, gestorCartelera);
                        } else {
                            System.out.println("Cartelera no disponible.");
                        }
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
                        // Regresa al menu inicial cerrando la sesion actual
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
                // Excepcion cuando el usuario ingresa un tipo de dato no esperado por teclado
                System.out.println("Entrada no valida. Por favor ingresa un numero.");
                scanner.nextLine();
                opcion = -1;
            }
        } while (opcion != 0);
    }
}
