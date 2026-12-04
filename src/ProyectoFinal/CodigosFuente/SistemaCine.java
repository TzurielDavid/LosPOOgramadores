import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Clase principal del sistema del cine. Crea todos los gestores y menus, contiene el metodo
 * main que arranca el programa, y maneja el registro de clientes, el inicio y cierre de
 * sesion, y el menu que corresponde a cada tipo de usuario. Tambien carga el catalogo
 * de precios de la dulceria desde un archivo de texto.
 *
 * @version 1.0
 */

public class SistemaCine {

        // ATRIBUTOS
    /** Cuenta que tiene la sesion iniciada, o null si no hay ninguna. */
    private Persona usuarioActual;
    /** Gestor que administra las cuentas de usuario. */
    private GestorUsuarios gestorUsuarios;
    /** Gestor que administra la cartelera del cine. */
    private GestorCartelera gestorCartelera;
    /** Gestor que procesa los pagos. */
    private GestorPagos gestorPagos;
    /** Gestor que consulta las notificaciones de la dulceria. */
    private GestorNotificaciones gestorNotificaciones;
    /** Gestor que lee y escribe los archivos del sistema. */
    private GestorArchivos gestorArchivos;
    /** Scanner compartido para leer lo que el usuario escribe en la consola. */
    private Scanner scanner;
    /** Menu principal, que muestra la pantalla inicial y los menus por tipo de usuario. */
    private MenuPrincipal menuPrincipal;

    // CONSTRUCTOR
    /**
     * Metodo constructor que crea el SistemaCine. Crea el scanner, el directorio
     * "ArchivosAplicacion" y todos los gestores, carga el catalogo de precios y arma
     * los menus de administrador, boletos, dulceria y principal.
     */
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
                new MenuAdministrador(gestorCartelera, gestorUsuarios);

        MenuBoletos menuBoletos =
                new MenuBoletos(gestorCartelera);

        MenuDulceria menuDulceria =
                new MenuDulceria(gestorPagos, catalogoPrecios, gestorUsuarios, gestorNotificaciones, scanner);

        menuPrincipal = new MenuPrincipal(
                this,
                menuAdministrador,
                menuBoletos,
                menuDulceria,
                scanner
        );
    }

    // METODO MAIN
    /**
     * Metodo principal que arranca el programa: crea el sistema y lo inicia.
     *
     * @param args argumentos de la linea de comandos (no se usan)
     */
    public static void main(String[] args) {

        SistemaCine sistemaCine = new SistemaCine();
        sistemaCine.iniciar();
    }

    // INICIAR SISTEMA
    /**
     * Inicia el sistema mostrando la pantalla inicial. Cuando el usuario sale,
     * imprime un mensaje de despedida.
     */
    public void iniciar() {

        menuPrincipal.mostrarPantallaInicial();
        System.out.println("Hasta pronto!");
    }

    // INICIAR SESION
    /**
     * Pide el nickname y la contrasena hasta que correspondan a una cuenta registrada, y
     * abre el menu que le toca segun su tipo de usuario. El usuario puede escribir 0 como
     * nickname para regresar a la pantalla inicial. Al terminar el menu, cierra la sesion.
     */
    public void iniciarSesion() {

        System.out.println(
                "\n" + " Ingreso al sistema "
        );

        Persona cuenta = null;

        while (cuenta == null) {

            System.out.println(
                    "Escribe 0 como nickname para regresar a la pantalla inicial"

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
                        "Los datos no son correctos. Intenta de nuevo."

                );
            }
        }

        usuarioActual = cuenta;

        mostrarMenuPorRol();
        cerrarSesion();
    }

    // REGISTRAR CLIENTE
    /**
     * Registra un cliente nuevo. Pide sus datos (nombre, edad, nickname, contrasena con
     * confirmacion, correo, celular y tarjeta de 16 digitos), los muestra para que el usuario
     * los confirme (repite la captura si no son correctos) y los guarda con el GestorUsuarios.
     * Avisa si se registro o si el nickname ya estaba en uso, y deja el mensaje en pantalla
     * cinco segundos.
     */
    public void registrarCliente() {

        System.out.println(
                "\n" + " Nuevo registro de cliente "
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
                        "Las contrasenas no coinciden. Vuelve a ingresar los datos."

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
                    "\n" + "Usuario registrado correctamente."

            );

        } else {

            System.out.println(
                    "\n" + "No se pudo registrar al usuario: el nickname ya esta en uso."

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
    /**
     * Muestra el menu que corresponde al tipo de la cuenta con sesion iniciada: el del
     * administrador, el del vendedor de dulceria o el del cliente. Si no hay sesion
     * iniciada, avisa con un mensaje.
     */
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
    /**
     * Cierra la sesion actual: deja de haber un usuario activo y avisa con un mensaje.
     */
    public void cerrarSesion() {

        usuarioActual = null;
        System.out.println("Sesion cerrada.");
    }

    // GETTERS
    /**
     * Devuelve el gestor de archivos.
     *
     * @return el gestor de archivos
     */
    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    /**
     * Devuelve el gestor de notificaciones.
     *
     * @return el gestor de notificaciones
     */
    public GestorNotificaciones getGestorNotificaciones() {
        return gestorNotificaciones;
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
     * Devuelve el gestor de pagos.
     *
     * @return el gestor de pagos
     */
    public GestorPagos getGestorPagos() {
        return gestorPagos;
    }

    /**
     * Devuelve el gestor de usuarios.
     *
     * @return el gestor de usuarios
     */
    public GestorUsuarios getGestorUsuarios() {
        return gestorUsuarios;
    }

    // CARGAR CATALOGO DE PRECIOS
    /**
     * Carga el catalogo de precios de la dulceria desde el archivo "precios.txt". Si el
     * archivo no existe o esta vacio, lo crea con precios predeterminados. Cada linea tiene
     * el formato producto,tamano,precio, y se guarda en el catalogo con la clave
     * PRODUCTO_TAMANO en mayusculas (por ejemplo PALOMITAS_JUMBO). Las lineas con formato
     * incorrecto se ignoran, y las que tienen un precio que no es numero se avisan en pantalla.
     *
     * @return catalogo que relaciona la clave de cada producto con su precio
     */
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
    /**
     * Muestra un mensaje y lee un texto del teclado. Repite la pregunta hasta que
     * el usuario escriba algo que no este vacio.
     *
     * @param mensaje mensaje que se muestra antes de leer
     * @return el texto escrito, sin espacios al inicio ni al final
     */
    private String leerTexto(String mensaje) {

        String texto = "";

        while (texto.isEmpty()) {

            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println(
                        "El dato no puede estar vacio."

                );
            }
        }

        return texto;
    }

    // LEER NUMERO ENTERO
    /**
     * Muestra un mensaje y lee un numero entero del teclado. Repite la pregunta hasta que
     * el valor sea un entero dentro del rango indicado.
     *
     * @param mensaje mensaje que se muestra antes de leer
     * @param minimo valor minimo aceptado
     * @param maximo valor maximo aceptado
     * @return el numero escrito, entre minimo y maximo
     */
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
    /**
     * Muestra un mensaje y lee un dato formado solo por digitos. Repite la pregunta hasta
     * que el dato tenga solo digitos y, si se indico una longitud, exactamente esa cantidad.
     *
     * @param mensaje mensaje que se muestra antes de leer
     * @param longitud cantidad exacta de digitos que debe tener, o 0 para aceptar cualquier cantidad
     * @return el dato escrito, formado solo por digitos
     */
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
                        "El dato solo debe tener digitos."

                );

            } else {

                System.out.println(
                        "El dato debe tener exactamente "
                        + longitud + " digitos."

                );
            }
        }
    }

    // CONFIRMAR DATOS
    /**
     * Muestra un mensaje y pide una confirmacion de si o no. Repite la pregunta hasta que
     * el usuario responda s, si, n o no (sin distinguir mayusculas).
     *
     * @param mensaje mensaje que se muestra antes de leer
     * @return true si el usuario respondio que si, false si respondio que no
     */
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