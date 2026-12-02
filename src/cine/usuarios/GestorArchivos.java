import java.io.*;

public class GestorArchivos {

    private String directorioBase;
  
    public GestorArchivos(String directorioBase) {
        this.directorioBase = directorioBase;
    }
    public void crearDirectorio() {
        File carpeta = new File(directorioBase);
        if (!carpeta.exists()) {
            if (!carpeta.mkdirs()) {
                System.err.println("No se pudo crear la carpeta " + directorioBase);
            }
        }
    }

    public void guardarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, false);
    }
    public void agregarTexto(String ruta, String contenido) {
        escribirTexto(ruta, contenido, true);
    }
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
