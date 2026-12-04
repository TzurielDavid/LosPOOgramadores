import java.io.*;

/**
 * Clase que se encarga de leer y escribir archivos del sistema dentro de un directorio base.
 * Permite guardar, agregar y leer texto, y guardar y leer bytes (por ejemplo, objetos
 * serializados como las cuentas de usuario). Las rutas que recibe son relativas
 * al directorio base y, al escribir, crea las subcarpetas que hagan falta.
 *
 * @version 1.0
 */

public class GestorArchivos {

    /** Directorio base donde se guardan todos los archivos del sistema. */
    private String directorioBase;

    /**
     * Metodo constructor que crea un GestorArchivos. No crea la carpeta; para eso se usa
     * crearDirectorio().
     *
     * @param directorioBase ruta del directorio base donde se guardan los archivos
     */
    public GestorArchivos(String directorioBase) {
        this.directorioBase = directorioBase;
    }

    /**
     * Crea el directorio base si todavia no existe. Si no se puede crear, imprime
     * un mensaje en la salida de errores.
     */
    public void crearDirectorio() {
        File carpeta = new File(directorioBase);
        if (!carpeta.exists()) {
            if (!carpeta.mkdirs()) {
                System.err.println("No se pudo crear la carpeta " + directorioBase);
            }
        }
    }

    /**
     * Guarda un texto en un archivo. Si el archivo ya existe, reemplaza su contenido.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @param contenido texto que se escribe en el archivo
     */
    public void guardarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, false);
    }

    /**
     * Agrega un texto al final de un archivo, sin borrar lo que ya tiene. Si el archivo
     * no existe, lo crea. No agrega salto de linea, asi que el contenido debe incluirlo
     * si se quiere una linea nueva.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @param contenido texto que se agrega al archivo
     */
    public void agregarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, true);
    }

    /**
     * Lee todo el contenido de un archivo de texto, linea por linea. Cada linea termina
     * con un salto de linea en el texto devuelto.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @return el contenido del archivo, o una cadena vacia si no existe o hubo un error al leerlo
     */
    public String leerTexto(String ruta) {
        File archivo = new File(directorioBase + "/" + ruta);
        StringBuilder contenido = new StringBuilder();
        if (!archivo.exists()) {
            return "";
        }
        try {
            BufferedReader bufferDeLectura = new BufferedReader(new FileReader(archivo));
            String linea = bufferDeLectura.readLine();
            while (linea != null) {
                contenido.append(linea).append("\n");
                linea = bufferDeLectura.readLine();
            }
            bufferDeLectura.close();
        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo " + ruta + ": " + e.getMessage());
            return "";
        }
        return contenido.toString();
    }

    /**
     * Guarda un arreglo de bytes en un archivo, reemplazando su contenido si ya existe.
     * Crea las subcarpetas de la ruta si hacen falta. Si ocurre un error, imprime
     * un mensaje en la salida de errores.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @param datos bytes que se guardan en el archivo
     */
    public void guardarBytes(String ruta, byte[] datos) {
        crearCarpetasDe(ruta);
        try {
            FileOutputStream flujoDeSalida = new FileOutputStream(directorioBase + "/" + ruta);
            flujoDeSalida.write(datos);
            flujoDeSalida.close();
        } catch (IOException ex) {
            System.err.println("No se pudo guardar el archivo " + ruta + ": " + ex.getMessage());
        }
    }

    /**
     * Lee todos los bytes de un archivo.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @return los bytes del archivo, o null si el archivo no existe o hubo un error al leerlo
     */
    public byte[] leerBytes(String ruta) {
        File archivo = new File(directorioBase + "/" + ruta);
        if (!archivo.exists()) {
            return null;
        }
        byte[] datos = new byte[(int) archivo.length()];
        try {
            FileInputStream flujoDeEntrada = new FileInputStream(archivo);
            int leidos = 0;
            while (leidos < datos.length) {
                int cantidad = flujoDeEntrada.read(datos, leidos, datos.length - leidos);
                if (cantidad == -1) {
                    break;
                }
                leidos = leidos + cantidad;
            }
            flujoDeEntrada.close();
        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo " + ruta + ": " + e.getMessage());
            return null;
        }
        return datos;
    }

    /**
     * Escribe un texto en un archivo, ya sea reemplazando su contenido o agregandolo al final.
     * Crea las subcarpetas de la ruta si hacen falta. Si ocurre un error, imprime
     * un mensaje en la salida de errores.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     * @param contenido texto que se escribe
     * @param agregar true para agregar al final del archivo, false para reemplazar su contenido
     */
    private void escribirTexto(String ruta, String contenido, boolean agregar) {
        crearCarpetasDe(ruta);
        try {
            PrintWriter escritor = new PrintWriter(new BufferedWriter(new FileWriter(directorioBase + "/" + ruta, agregar)));
            escritor.print(contenido);
            escritor.close();
        } catch (IOException ex) {
            System.err.println("No se pudo escribir el archivo " + ruta + ": " + ex.getMessage());
        }
    }

    /**
     * Crea las subcarpetas que aparecen en la ruta de un archivo (la parte anterior al ultimo
     * "/"), dentro del directorio base. Si la ruta no tiene subcarpetas, no hace nada.
     *
     * @param ruta ruta del archivo, relativa al directorio base
     */
    private void crearCarpetasDe(String ruta) {
        int posicion = ruta.lastIndexOf("/");
        if (posicion != -1) {
            File subcarpeta = new File(directorioBase + "/" + ruta.substring(0, posicion));
            if (!subcarpeta.exists()) {
                subcarpeta.mkdirs();
            }
        }
    }
}
