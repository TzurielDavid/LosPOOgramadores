import java.io.*;

/**
 * Lee y escribe los archivos de la aplicacion dentro de una carpeta base (ArchivosAplicacion).
 * Los archivos de texto se manejan con flujos de caracteres y los archivos de bytes con flujos de bytes. 
 * Si una ruta incluye subcarpetas, se crean al guardar.
 *
 * @version 1.0
 */
public class GestorArchivos {
    /** Carpeta donde se guardan todos los archivos de la aplicacion. */
    private String directorioBase;

    /**
     * Metodod constructor que crea el gestor para una carpeta base.
     *
     * @param directorioBase nombre de la carpeta donde se guardaran los archivos
     */
    public GestorArchivos(String directorioBase) {
        this.directorioBase = directorioBase;
    }
    /**
     * Crea la carpeta base si todavia no existe.
     */
    public void crearDirectorio() {
        // objeto File que referencia a la carpeta base
        File carpeta = new File(directorioBase);
        if (!carpeta.exists()) {
            if (!carpeta.mkdirs()) {
                System.err.println("No se pudo crear la carpeta " + directorioBase);
            }
        }
    }
    /**
     * Guarda un texto en un archivo. Si el archivo ya existe, se sobrescribe.
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     * @param contenido texto que se guarda
     */
    public void guardarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, false);
    }
    /**
     * Agrega un texto al final de un archivo. Si el archivo no existe, se crea.
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     * @param contenido texto que se agrega
     */
    public void agregarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, true);
    }
    /**
     * Lee el contenido completo de un archivo de texto, linea por linea.
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     * @return el contenido del archivo con las lineas separadas por saltos de linea, o una cadena
     *         vacia si el archivo no existe o no se pudo leer
     */
    public String leerTexto(String ruta) {
        // objeto File que referencia al archivo de texto
        File archivo = new File(directorioBase + "/" + ruta);
        // texto leido del archivo
        StringBuilder contenido = new StringBuilder();
        if (!archivo.exists()) {
            return "";
        }
        try {
            // flujo de caracteres con buffer para leer el archivo
            BufferedReader bufferDeLectura = new BufferedReader(new FileReader(archivo));
            // linea leida en cada vuelta del ciclo (null cuando ya no hay mas lineas)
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
     * Guarda un arreglo de bytes en un archivo. Si el archivo ya existe, se sobrescribe.
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     * @param datos bytes que se guardan
     */
    public void guardarBytes(String ruta, byte[] datos) {
        crearCarpetasDe(ruta);
        try {
            // flujo de bytes para escribir en el archivo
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
     * @param ruta ruta del archivo dentro de la carpeta base
     * @return los bytes del archivo, o null si el archivo no existe o no se pudo leer
     */
    public byte[] leerBytes(String ruta) {
        // objeto File que referencia al archivo de bytes
        File archivo = new File(directorioBase + "/" + ruta);
        if (!archivo.exists()) {
            return null;
        }
        // arreglo con el tamano exacto del archivo, donde se guardan los bytes leidos
        byte[] datos = new byte[(int) archivo.length()];
        try {
            // flujo de bytes para leer el archivo
            FileInputStream flujoDeEntrada = new FileInputStream(archivo);
            // cantidad de bytes leidos hasta el momento
            int leidos = 0;
            while (leidos < datos.length) {
                // bytes leidos en esta vuelta (-1 si se llego al final del archivo)
                int cantidad = flujoDeEntrada.read(datos, leidos, datos.length - leidos);
                if (cantidad == -1) {
                    break;
                }
                leidos = leidos + cantidad;
            }
            flujoDeEntrada.close();
        } catch (IOException ex) {
            System.err.println("No se pudo leer el archivo " + ruta + ": " + ex.getMessage());
            return null;
        }
        return datos;
    }

    /**
     * Escribe un texto en un archivo, sobrescribiendolo o agregandolo al final.
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     * @param contenido texto que se escribe
     * @param agregar true para agregar al final del archivo, false para sobrescribirlo
     */
    private void escribirTexto(String ruta, String contenido, boolean agregar) {
        crearCarpetasDe(ruta);
        try {
            // flujo de caracteres con buffer; el segundo parametro de FileWriter indica si se agrega al final
            PrintWriter escritor = new PrintWriter(new BufferedWriter(new FileWriter(directorioBase + "/" + ruta, agregar)));
            escritor.print(contenido);
            escritor.close();
        } catch (IOException e) {
            System.err.println("No se pudo escribir el archivo " + ruta + ": " + e.getMessage());
        }
    }
    /**
     * Crea las subcarpetas de una ruta (por ejemplo "notificaciones" en "notificaciones/orden.txt").
     *
     * @param ruta ruta del archivo dentro de la carpeta base
     */
    private void crearCarpetasDe(String ruta) {
        // posicion de la ultima diagonal de la ruta (-1 si el archivo va directo en la carpeta base)
        int posicion = ruta.lastIndexOf("/");
        if (posicion != -1) {
            // objeto File que referencia a la subcarpeta del archivo
            File subcarpeta = new File(directorioBase + "/" + ruta.substring(0, posicion));
            if (!subcarpeta.exists()) {
                subcarpeta.mkdirs();
            }
        }
    }
}
