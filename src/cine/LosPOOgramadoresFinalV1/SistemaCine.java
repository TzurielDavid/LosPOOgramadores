
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaCine {

    // Codigos ANSI para decorar en consola
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_ROSA = "\u001B[105m";
    public static final String TEXTO_ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";

    // ATRIBUTOS
    private Persona usuarioActual;
    private GestorUsuarios gestorUsuarios;
    private GestorCartelera gestorCartelera;
    private GestorPagos gestorPagos;
    private GestorNotificaciones gestorNotificaciones;
    private GestorArchivos gestorArchivos;
    private Scanner scanner;
    private MenuPrincipal menuPrincipal;

    // CONSTRUCTOR
    public SistemaCine() {

        scanner = new Scanner(System.in);

        gestorArchivos = new GestorArchivos("ArchivosAplicacion");
        gestorArchivos.crearDirectorio();

        gestorUsuarios = new GestorUsuarios(gestorArchivos);

        // Constructor sin parametros
        gestorCartelera = new GestorCartelera();

        gestorPagos = new GestorPagos();

        // Constructor sin parametros
        gestorNotificaciones = new GestorNotificaciones();

        // Cargar precios desde archivo de texto
        Map<String, Float> catalogoPrecios = cargarCatalogoPrecios();

        // Crear menus con sus constructores actuales
        MenuAdministrador menuAdministrador =
                new MenuAdministrador(gestorCartelera);

        MenuBoletos menuBoletos =
                new MenuBoletos(gestorCartelera);

        MenuDulceria menuDulceria =
                new MenuDulceria(gestorPagos, catalogoPrecios);

        menuPrincipal = new MenuPrincipal(
                this,
                menuAdministrador,
                menuBoletos,
                menuDulceria,
                scanner
        );
    }

    // METODO MAIN
    public static void main(String[] args) {

        SistemaCine sistemaCine = new SistemaCine();
        sistemaCine.iniciar();
    }

    // INICIAR SISTEMA
    public void iniciar() {

        menuPrincipal.mostrarPantallaInicial();
        System.out.println("Hasta pronto!");
    }

    // INICIAR SESION
    public void iniciarSesion() {

        System.out.println(
                "\n" + FONDO_ROSA + " Ingreso al sistema " + RESET
        );

        Persona cuenta = null;

        while (cuenta == null) {

            System.out.println(
                    TEXTO_ROJO
                    + "Escribe 0 como nickname para regresar a la pantalla inicial"
                    + RESET
            );

            String nickname = leerTexto("Nickname: ");

            if (nickname.equals("0")) {
                return;
            }

            String contrasena = leerTexto("Contrasena: ");

            cuenta = gestorUsuarios.autenticar(
                    nickname,
                    contrasena
            );

            if (cuenta == null) {
                System.out.println(
                        TEXTO_ROJO
                        + "Los datos no son correctos. Intenta de nuevo."
                        + RESET
                );
            }
        }

        usuarioActual = cuenta;

        mostrarMenuPorRol();
        cerrarSesion();
    }

    // REGISTRAR CLIENTE
    public void registrarCliente() {

        System.out.println(
                "\n" + FONDO_ROSA + " Nuevo registro de cliente " + RESET
        );

        Cliente nuevoCliente = null;

        while (nuevoCliente == null) {

            String nombres = leerTexto("Nombre(s): ");
            String apellidoPaterno = leerTexto("Apellido paterno: ");
            String apellidoMaterno = leerTexto("Apellido materno: ");

            int edad = leerEntero("Edad: ", 1, 120);

            String nickname = leerTexto("Nickname: ");
            String contrasena = leerTexto("Contrasena: ");
            String confirmacion = leerTexto("Confirma la contrasena: ");

            if (!contrasena.equals(confirmacion)) {

                System.out.println(
                        TEXTO_ROJO
                        + "Las contrasenas no coinciden. Vuelve a ingresar los datos."
                        + RESET
                );

                continue;
            }

            String correo = leerTexto("Correo electronico: ");
            String celular = leerDigitos("Numero de celular: ", 0);
            String tarjeta = leerDigitos("Numero de tarjeta bancaria: ", 16);

            // Confirmar datos del cliente
            System.out.println("\nDatos ingresados:");

            System.out.println(
                    "Nombre: " + nombres + " "
                    + apellidoPaterno + " " + apellidoMaterno
            );

            System.out.println("Edad: " + edad);
            System.out.println("Nickname: " + nickname);
            System.out.println("Contrasena: ********");
            System.out.println("Correo electronico: " + correo);
            System.out.println("Celular: " + celular);
            System.out.println("Tarjeta bancaria: ************"
                    + tarjeta.substring(12));

            if (confirmar("Los datos son correctos? (s/n): ")) {

                nuevoCliente = new Cliente(
                        nombres,
                        apellidoPaterno,
                        apellidoMaterno,
                        nickname,
                        contrasena,
                        correo,
                        celular,
                        edad,
                        tarjeta
                );
            }
        }

        boolean registrado = gestorUsuarios.registrarCliente(nuevoCliente);

        if (registrado) {

            System.out.println(
                    "\n" + VERDE
                    + "Usuario registrado correctamente."
                    + RESET
            );

        } else {

            System.out.println(
                    "\n" + TEXTO_ROJO
                    + "No se pudo registrar al usuario: el nickname ya esta en uso."
                    + RESET
            );
        }

        // Mostrar el resultado durante cinco segundos
        try {

            Thread.sleep(5000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Espera interrumpida.");
        }
    }

    // MOSTRAR MENU SEGUN EL TIPO DE USUARIO
    public void mostrarMenuPorRol() {

        if (usuarioActual == null) {
            System.out.println("No hay una sesion iniciada.");
            return;
        }

        System.out.println(
                "\nSesion iniciada como: "
                + usuarioActual.getTipoUsuario()
        );

        if (usuarioActual instanceof Administrador) {

            menuPrincipal.mostrarMenuAdministrador(
                    (Administrador) usuarioActual
            );

        } else if (usuarioActual instanceof VendedorDulceria) {

            menuPrincipal.mostrarMenuVendedor(
                    (VendedorDulceria) usuarioActual
            );

        } else if (usuarioActual instanceof Cliente) {

            menuPrincipal.mostrarMenuCliente(
                    (Cliente) usuarioActual
            );
        }
    }

    // CERRAR SESION
    public void cerrarSesion() {

        usuarioActual = null;
        System.out.println("Sesion cerrada.");
    }

    // GETTERS
    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    public GestorNotificaciones getGestorNotificaciones() {
        return gestorNotificaciones;
    }

    public GestorCartelera getGestorCartelera() {
        return gestorCartelera;
    }

    public GestorPagos getGestorPagos() {
        return gestorPagos;
    }

    public GestorUsuarios getGestorUsuarios() {
        return gestorUsuarios;
    }

    // CARGAR CATALOGO DE PRECIOS
    private Map<String, Float> cargarCatalogoPrecios() {

        Map<String, Float> catalogo = new HashMap<>();

        String contenido = gestorArchivos.leerTexto("precios.txt");

        // Crear el archivo con los precios predeterminados si no existe
        if (contenido == null || contenido.trim().isEmpty()) {

            contenido = "palomitas,mediano,50\n"
                    + "palomitas,grande,65\n"
                    + "palomitas,jumbo,80\n"
                    + "palomitas,mega,95\n"
                    + "refresco,mediano,30\n"
                    + "refresco,grande,40\n"
                    + "refresco,jumbo,50\n"
                    + "refresco,mega,60\n"
                    + "nachos,personal,45\n"
                    + "nachos,jumbo,70\n"
                    + "nachos,mega,90\n";

            gestorArchivos.guardarTexto(
                    "precios.txt",
                    contenido
            );
        }

        // Leer cada linea del archivo
        String[] lineas = contenido.split("\\R");

        for (String linea : lineas) {

            String[] datos = linea.trim().split(",");

            if (datos.length != 3) {
                continue;
            }

            try {

                String producto = datos[0].trim().toUpperCase();
                String tamano = datos[1].trim().toUpperCase();

                float precio = Float.parseFloat(
                        datos[2].trim()
                );

                String clave = producto + "_" + tamano;

                catalogo.put(clave, precio);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Precio invalido en la linea: "
                        + linea
                );
            }
        }

        return catalogo;
    }

    // LEER TEXTO
    private String leerTexto(String mensaje) {

        String texto = "";

        while (texto.isEmpty()) {

            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println(
                        TEXTO_ROJO
                        + "El dato no puede estar vacio."
                        + RESET
                );
            }
        }

        return texto;
    }

    // LEER NUMERO ENTERO
    private int leerEntero(String mensaje, int minimo, int maximo) {

        while (true) {

            System.out.print(mensaje);

            String entrada = scanner.nextLine().trim();

            try {

                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.println(
                        "El numero debe estar entre "
                        + minimo + " y " + maximo + "."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Entrada no valida. Escribe un numero entero."
                );
            }
        }
    }

    // LEER SOLO DIGITOS
    private String leerDigitos(String mensaje, int longitud) {

        while (true) {

            String dato = leerTexto(mensaje);

            boolean soloDigitos = true;

            for (int i = 0; i < dato.length(); i++) {

                if (!Character.isDigit(dato.charAt(i))) {
                    soloDigitos = false;
                    break;
                }
            }

            if (soloDigitos
                    && (longitud == 0 || dato.length() == longitud)) {

                return dato;
            }

            if (longitud == 0) {

                System.out.println(
                        TEXTO_ROJO
                        + "El dato solo debe tener digitos."
                        + RESET
                );

            } else {

                System.out.println(
                        TEXTO_ROJO
                        + "El dato debe tener exactamente "
                        + longitud + " digitos."
                        + RESET
                );
            }
        }
    }

    // CONFIRMAR DATOS
    private boolean confirmar(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String respuesta = scanner.nextLine().trim();

            if (respuesta.equalsIgnoreCase("s")
                    || respuesta.equalsIgnoreCase("si")) {

                return true;
            }

            if (respuesta.equalsIgnoreCase("n")
                    || respuesta.equalsIgnoreCase("no")) {

                return false;
            }

            System.out.println("Responde s o n.");
        }
    }
}
