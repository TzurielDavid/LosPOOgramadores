package cine.main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaCine {

    // Codigos ANSI para decorar en consola
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_ROSA = "\u001B[105m";
    public static final String TEXTO_ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";

    /** Cuenta que tiene la sesion abierta; es null cuando no hay una sesion iniciada. */
    private Persona usuarioActual;
    /** Gestor de las cuentas de usuario. */
    private GestorUsuarios gestorUsuarios;
    /** Gestor de las peliculas y las funciones. */
    private GestorCartelera gestorCartelera;
    /** Gestor que simula el cargo a la tarjeta bancaria. */
    private GestorPagos gestorPagos;
    /** Gestor de las notificaciones de dulceria. */
    private GestorNotificaciones gestorNotificaciones;
    /** Adicion al UML: gestor de archivos que se comparte con los demas gestores. */
    private GestorArchivos gestorArchivos;
    /** Adicion al UML: unico Scanner del teclado, que se comparte con los menus. */
    private Scanner scanner;
    /** Adicion al UML: menu principal que dirige la navegacion. */
    private MenuPrincipal menuPrincipal;

    public SistemaCine() {
        scanner = new Scanner(System.in);
        gestorArchivos = new GestorArchivos("ArchivosAplicacion");
        gestorArchivos.crearDirectorio();
        gestorUsuarios = new GestorUsuarios(gestorArchivos);
        gestorCartelera = new GestorCartelera(gestorArchivos);
        gestorPagos = new GestorPagos();
        gestorNotificaciones = new GestorNotificaciones(gestorArchivos);
        // precios de la dulceria leidos del archivo de texto
        List<PrecioProducto> catalogoPrecios = cargarCatalogoPrecios();
        //menu del administrador
        MenuAdministrador menuAdministrador = new MenuAdministrador(gestorCartelera, gestorUsuarios);
        // menu de compra de boletos
        MenuBoletos menuBoletos = new MenuBoletos(gestorCartelera, gestorPagos, scanner);
        // menu de compra en la dulceria
        MenuDulceria menuDulceria = new MenuDulceria(gestorPagos, catalogoPrecios);
        menuPrincipal = new MenuPrincipal(this, menuAdministrador, menuBoletos, menuDulceria, scanner);
    }

    /**
     * Punto de entrada de la aplicacion.
     *
     */
    public static void main(String[] args) {
        // sistema que se va a ejecutar
        SistemaCine sistemaCine = new SistemaCine();
        sistemaCine.iniciar();
    }

    public void iniciar() {
        menuPrincipal.mostrarPantallaInicial();
        System.out.println("Hasta pronto!");
    }

    public void iniciarSesion() {
        System.out.println("\n" + FONDO_ROSA + " Ingreso al sistema " + RESET);
        // cuenta encontrada con los datos escritos (null mientras los datos no sean correctos)
        Persona cuenta = null;
        while (cuenta == null) {
            System.out.println(TEXTO_ROJO + "Escribe 0 como nickname para regresar a la pantalla inicial" + RESET);
            // nickname escrito por el usuario
            String nickname = leerTexto("Nickname: ");
            if (nickname.equals("0")) {
                return;
            }
            // contrasena escrita por el usuario
            String contrasena = leerTexto("Contrasena: ");
            cuenta = gestorUsuarios.autenticar(nickname, contrasena);
            if (cuenta == null) {
                System.out.println(TEXTO_ROJO + "Los datos no son correctos. Intenta de nuevo." + RESET);
            }
        }
        usuarioActual = cuenta;
        mostrarMenuPorRol();
        cerrarSesion();
    }

    public void registrarCliente() {
        System.out.println("\n" + FONDO_ROSA + " Nuevo registro de cliente " + RESET);
        // cliente armado con los datos que el usuario confirmo como correctos (null mientras no se confirme)
        Cliente nuevoCliente = null;
        while (nuevoCliente == null) {
            // nombre o nombres de pila
            String nombres = leerTexto("Nombre(s): ");
            // apellido paterno
            String apellidoPaterno = leerTexto("Apellido paterno: ");
            // apellido materno
            String apellidoMaterno = leerTexto("Apellido materno: ");
            // edad en anos
            int edad = leerEntero("Edad: ", 1, 120);
            // nombre de usuario
            String nickname = leerTexto("Nickname: ");
            // contrasena elegida
            String contrasena = leerTexto("Contrasena: ");
            // segunda captura de la contrasena para comprobar que coincide
            String confirmacion = leerTexto("Confirma la contrasena: ");
            if (!contrasena.equals(confirmacion)) {
                System.out.println(TEXTO_ROJO + "Las contrasenas no coinciden. Vuelve a ingresar los datos." + RESET);
                continue;
            }
            // correo electronico
            String correo = leerTexto("Correo electronico: ");
            // numero de celular 
            String celular = leerDigitos("Numero de celular: ", 0);
            // numero de tarjeta bancaria
            String tarjeta = leerDigitos("Numero de tarjeta bancaria: ", 16);

            System.out.println("\nDatos ingresados:");
            System.out.println("Nombre: " + nombres + " " + apellidoPaterno + " " + apellidoMaterno);
            System.out.println("Edad: " + edad);
            System.out.println("Nickname: " + nickname);
            System.out.println("Contrasena: " + contrasena);
            System.out.println("Correo electronico: " + correo);
            System.out.println("Celular: " + celular);
            System.out.println("Tarjeta bancaria: " + tarjeta);
            if (confirmar("Los datos son correctos? (s/n): ")) {
                nuevoCliente = new Cliente(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena,
                        correo, celular, edad, tarjeta);
            }
        }
        // true si la cuenta se pudo registrar (false si el nickname ya estaba en uso)
        boolean registrado = gestorUsuarios.registrarCliente(nuevoCliente);
        if (registrado) {
            System.out.println("\n" + VERDE + "Usuario registrado correctamente." + RESET);
        } else {
            System.out.println("\n" + TEXTO_ROJO + "No se pudo registrar al usuario: el nickname ya esta en uso." + RESET);
        }
        // el resultado se muestra durante 5 segundos
        try {
            Thread.sleep(5000);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    public void mostrarMenuPorRol() {
        System.out.println("\nSesion iniciada como: " + usuarioActual.getTipoUsuario());
        if (usuarioActual instanceof Administrador) {
            menuPrincipal.mostrarMenuAdministrador((Administrador) usuarioActual);
        } else if (usuarioActual instanceof VendedorDulceria) {
            menuPrincipal.mostrarMenuVendedor((VendedorDulceria) usuarioActual);
        } else if (usuarioActual instanceof Cliente) {
            menuPrincipal.mostrarMenuCliente((Cliente) usuarioActual);
        }
    }

    /**
     * Cierra la sesion actual.
     */
    public void cerrarSesion() {
        usuarioActual = null;
        System.out.println("Sesion cerrada.");
    }

    public GestorArchivos getGestorArchivos() {
        return gestorArchivos;
    }

    public GestorNotificaciones getGestorNotificaciones() {
        return gestorNotificaciones;
    }

    private List<PrecioProducto> cargarCatalogoPrecios() {
        // texto del archivo de precios (vacio si el archivo todavia no existe)
        String contenido = gestorArchivos.leerTexto("precios.txt");
        if (contenido.length() == 0) {
            contenido = "palomitas,mediano,50\npalomitas,grande,65\npalomitas,jumbo,80\npalomitas,mega,95\n"
                 + "refresco,mediano,30\nrefresco,grande,40\nrefresco,jumbo,50\nrefresco,mega,60\n"
                    + "nachos,personal,45\nnachos,jumbo,70\nnachos,mega,90\n";
            gestorArchivos.guardarTexto("precios.txt", contenido);
        }
        // precios leidos, en el mismo orden del archivo
        List<PrecioProducto> catalogo = new ArrayList<>();
        // posicion donde empieza la linea que se esta leyendo
        int inicio = 0;
        while (inicio < contenido.length()) {
            // posicion donde termina la linea (el salto de linea)
            int fin = contenido.indexOf("\n", inicio);
            if (fin == -1) {
                fin = contenido.length();
            }
            // linea actual del archivo
            String linea = contenido.substring(inicio, fin).trim();
            inicio = fin + 1;
            // posiciones de la primera y de la ultima coma de la linea
            int primeraComa = linea.indexOf(",");
            int ultimaComa = linea.lastIndexOf(",");
            if (primeraComa > 0 && ultimaComa > primeraComa) {
                // producto, tamano y precio de la linea
                String producto = linea.substring(0, primeraComa).trim().toLowerCase();
                String tamano = linea.substring(primeraComa + 1, ultimaComa).trim().toLowerCase();
                try {
                    double precio = Double.parseDouble(linea.substring(ultimaComa + 1).trim());
                    catalogo.add(new PrecioProducto(producto, tamano, precio));
                } catch (NumberFormatException errorDeFormato) {
                    System.err.println("Linea de precios ignorada: " + linea);
                }
            }
        }
        return catalogo;
    }

    private String leerTexto(String mensaje) {
        // texto escrito por el usuario
        String texto = "";
        while (texto.length() == 0) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.length() == 0) {
                System.out.println(TEXTO_ROJO + "El dato no puede estar vacio." + RESET);
            }
        }
        return texto;
    }

    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            // texto escrito por el usuario
            String entrada = scanner.nextLine().trim();
            try {
                // numero obtenido del texto
                int numero = Integer.parseInt(entrada);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("El numero debe estar entre " + minimo + " y " + maximo + ".");
            } catch (NumberFormatException errorDeFormato) {
                // excepcion cuando el usuario escribe texto en lugar de un numero
                System.out.println("Entrada no valida. Escribe un numero entero.");
            }
        }
    }
    private String leerDigitos(String mensaje, int longitud) {
        while (true) {
            // dato escrito por el usuario
            String dato = leerTexto(mensaje);
            // true mientras todos los caracteres revisados sean digitos
            boolean soloDigitos = true;
            for (int i = 0; i < dato.length(); i++) {
                if (!Character.isDigit(dato.charAt(i))) {
                    soloDigitos = false;
                }
            }
            if (soloDigitos && (longitud == 0 || dato.length() == longitud)) {
                return dato;
            }
            if (longitud == 0) {
                System.out.println(TEXTO_ROJO + "El dato solo debe tener digitos." + RESET);
            } else {
                System.out.println(TEXTO_ROJO + "El dato debe tener exactamente " + longitud + " digitos." + RESET);
            }
        }
    }

    private boolean confirmar(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            // respuesta escrita por el usuario
            String respuesta = scanner.nextLine().trim();
            if (respuesta.equalsIgnoreCase("s") || respuesta.equalsIgnoreCase("si")) {
                return true;
            }
            if (respuesta.equalsIgnoreCase("n") || respuesta.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Responde s o n.");
        }
    }
}
