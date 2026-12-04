import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que guarda y carga en archivos las peliculas y las funciones de la cartelera. Usa
 * archivos binarios dentro de la carpeta "datos": peliculas.dat para las peliculas y
 * funciones.dat para las funciones, incluyendo el estado de los asientos de cada sala.
 * La usa el GestorCartelera.
 *
 * @version 1.0
 */

public class ArchivoCartelera {

    /** Carpeta donde se guardan los archivos de la cartelera. */
    private String carpeta;

    /**
     * Metodo constructor que crea un ArchivoCartelera. Usa la carpeta "datos" y la crea
     * si todavia no existe.
     */
    public ArchivoCartelera() {
        carpeta = "ArchivosAplicacion";
        new File(carpeta).mkdirs();
    }

    /**
     * Guarda la lista de peliculas en el archivo peliculas.dat, reemplazando lo que tenia.
     * Primero escribe la cantidad de peliculas y despues, de cada una, su titulo, generos,
     * sinopsis y duracion. Si los generos o la sinopsis son null, los guarda como texto vacio.
     *
     * @param peliculas lista de peliculas que se guarda
     * @return true si se guardo correctamente, false si hubo un error
     */
    public boolean guardarPeliculas(List<Pelicula> peliculas) {

        try (DataOutputStream salida = new DataOutputStream(
                new FileOutputStream(carpeta + "/peliculas.dat"))) {

            salida.writeInt(peliculas.size());

            for (Pelicula pelicula : peliculas) {
                salida.writeUTF(pelicula.getTitulo());
                salida.writeUTF(pelicula.getGeneros() == null ? "" : pelicula.getGeneros());
                salida.writeUTF(pelicula.getSinopsis() == null ? "" : pelicula.getSinopsis());
                salida.writeInt(pelicula.getDuracion());
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar peliculas: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carga las peliculas guardadas en el archivo peliculas.dat. Si el archivo no existe,
     * devuelve una lista vacia. Si ocurre un error al leer, imprime el mensaje y devuelve
     * las peliculas que alcanzo a leer.
     *
     * @return lista de peliculas cargadas (vacia si no hay ninguna)
     */
    public ArrayList<Pelicula> cargarPeliculas() {

        ArrayList<Pelicula> peliculas = new ArrayList<Pelicula>();
        File archivo = new File(carpeta + "/peliculas.dat");

        if (!archivo.exists()) {
            return peliculas;
        }

        try (DataInputStream entrada = new DataInputStream(
                new FileInputStream(archivo))) {

            int cantidad = entrada.readInt();

            for (int i = 0; i < cantidad; i++) {
                String titulo = entrada.readUTF();
                String generos = entrada.readUTF();
                String sinopsis = entrada.readUTF();
                int duracion = entrada.readInt();

                Pelicula pelicula = new Pelicula(
                    titulo, generos, sinopsis, duracion
                );

                peliculas.add(pelicula);
            }

        } catch (IOException e) {
            System.out.println("Error al cargar peliculas: " + e.getMessage());
        }

        return peliculas;
    }

    /**
     * Guarda la lista de funciones en el archivo funciones.dat, reemplazando lo que tenia.
     * Primero escribe la cantidad de funciones y despues, de cada una, el titulo de su
     * pelicula, el nombre de la sala, la fecha, la hora y la matriz de asientos de la sala
     * (con los ocupados marcados), de modo que las compras se conservan.
     *
     * @param funciones lista de funciones que se guarda
     * @return true si se guardo correctamente, false si hubo un error
     */
    public boolean guardarFunciones(List<Funcion> funciones) {

        try (DataOutputStream salida = new DataOutputStream(
                new FileOutputStream(carpeta + "/funciones.dat"))) {

            salida.writeInt(funciones.size());

            for (Funcion funcion : funciones) {
                salida.writeUTF(funcion.getPelicula().getTitulo());
                salida.writeUTF(funcion.getSala().getNombre());
                salida.writeUTF(funcion.getFecha().toString());
                salida.writeUTF(funcion.getHora().toString());

                String[][] asientos = funcion.getSala().getAsientos();

                salida.writeInt(asientos.length);

                for (int i = 0; i < asientos.length; i++) {
                    salida.writeInt(asientos[i].length);

                    for (int j = 0; j < asientos[i].length; j++) {
                        salida.writeUTF(asientos[i][j]);
                    }
                }
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar funciones: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carga las funciones guardadas en el archivo funciones.dat. Cada funcion se enlaza con
     * su pelicula buscandola por titulo en la lista recibida, y se reconstruye su sala con
     * los asientos tal como se guardaron. Si el archivo no existe, devuelve una lista vacia.
     * Si no encuentra la pelicula de una funcion, si la matriz de asientos no es valida
     * o si la fecha u hora no se pueden leer, imprime el error y devuelve las funciones
     * que alcanzo a cargar antes de fallar.
     *
     * @param peliculas peliculas ya cargadas, con las que se enlazan las funciones
     * @return lista de funciones cargadas (vacia si no hay ninguna)
     */
    public ArrayList<Funcion> cargarFunciones(List<Pelicula> peliculas) {

        ArrayList<Funcion> funciones = new ArrayList<Funcion>();
        File archivo = new File(carpeta + "/funciones.dat");

        if (!archivo.exists()) {
            return funciones;
        }

        try (DataInputStream entrada = new DataInputStream(
                new FileInputStream(archivo))) {

            int cantidad = entrada.readInt();

            for (int i = 0; i < cantidad; i++) {
                String titulo = entrada.readUTF();
                String nombreSala = entrada.readUTF();
                LocalDate fecha = LocalDate.parse(entrada.readUTF());
                LocalTime hora = LocalTime.parse(entrada.readUTF());

                int filas = entrada.readInt();

                String[][] asientosGuardados = new String[filas][];
                int columnas = 0;

                for (int f = 0; f < filas; f++) {
                    int cantidadColumnas = entrada.readInt();
                    asientosGuardados[f] = new String[cantidadColumnas];

                    if (f == 0) {
                        columnas = cantidadColumnas;
                    }

                    for (int c = 0; c < cantidadColumnas; c++) {
                        asientosGuardados[f][c] = entrada.readUTF();
                    }
                }

                Pelicula peliculaEncontrada = null;

                for (Pelicula pelicula : peliculas) {
                    if (pelicula.getTitulo().equalsIgnoreCase(titulo)) {
                        peliculaEncontrada = pelicula;
                        break;
                    }
                }

                if (peliculaEncontrada == null) {
                    throw new IOException("No existe la pelicula: " + titulo);
                }

                Sala sala = Sala.crearSalaCine(nombreSala);
                String[][] asientos = sala.getAsientos();
                if (asientos.length != asientosGuardados.length) {
                    // Compatibilidad con datos antiguos de una sala rectangular.
                    sala = new Sala(nombreSala, filas, columnas);
                    asientos = sala.getAsientos();
                }
                for (int f = 0; f < filas; f++) {
                    if (asientos[f].length != asientosGuardados[f].length) {
                        throw new IOException("Matriz de asientos invalida.");
                    }
                    for (int c = 0; c < asientos[f].length; c++) asientos[f][c] = asientosGuardados[f][c];
                }

                Funcion funcion = new Funcion(
                    peliculaEncontrada, sala, fecha, hora
                );

                funciones.add(funcion);
            }

        } catch (IOException | java.time.DateTimeException e) {
            System.out.println("Error al cargar funciones: " + e.getMessage());
        }

        return funciones;
    }
}