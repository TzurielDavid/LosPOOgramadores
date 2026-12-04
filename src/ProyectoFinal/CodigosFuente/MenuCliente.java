import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuCliente {

    private CarteleraDisponible carteleraDisponible;
    private GestorCartelera gestorCartelera;
    private MenuBoletos menuBoletos;
    private MenuDulceria menuDulceria;

    public MenuCliente(GestorCartelera gestorCartelera, MenuBoletos menuBoletos,
                       MenuDulceria menuDulceria) {
        this.carteleraDisponible = new CarteleraDisponible(gestorCartelera);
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

    public void mostrar(Scanner scanner, Cliente clienteActual) {
        int opcion = 0;

        do {
            System.out.println("\n" + " Bienvenido al menu del Cliente " );
            System.out.println("Selecciona el numero de la opcion:");
            System.out.println("1. " + "Ver funciones programadas" );
            System.out.println("2. " + "Comprar boletos" );
            System.out.println("3. " + "Comprar en dulceria" );
            System.out.println("4. Cerrar sesion");
            System.out.println("0. " + "Salir" );

            try {
                opcion = scanner.nextInt();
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
                            menuDulceria.realizarPedido(clienteActual);;
                        } else {
                            System.out.println("Modulo de dulceria no disponible.");
                        }
                        break;
                    case 4:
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
                System.out.println("Entrada no valida. Por favor ingresa un numero.");
                scanner.nextLine();
                opcion = -1;
            }
        } while (opcion != 0);
    }
}