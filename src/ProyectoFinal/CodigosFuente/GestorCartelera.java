import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que administra la cartelera del cine: las peliculas registradas y las funciones
 * programadas. Valida los datos antes de registrar una pelicula o una funcion, evita
 * duplicados y conflictos de horario en una misma sala, y guarda los cambios en archivos
 * usando un ArchivoCartelera. Al crearse, carga las peliculas y funciones guardadas.
 *
 * @version 1.0
 */

public class GestorCartelera {

    /** Lista de todas las peliculas registradas. */
    private ArrayList<Pelicula> peliculas;
    /** Lista de todas las funciones programadas. */
    private ArrayList<Funcion> funciones;
    /** Archivo donde se guardan y de donde se cargan las peliculas y las funciones. */
    private ArchivoCartelera archivo;

    /**
     * Metodo constructor que crea un GestorCartelera. Carga del archivo las peliculas
     * y las funciones guardadas (las funciones se enlazan con las peliculas cargadas).
     */
    public GestorCartelera() {
        archivo = new ArchivoCartelera();
        peliculas = archivo.cargarPeliculas();
        funciones = archivo.cargarFunciones(peliculas);
    }

    /**
     * Registra una pelicula nueva y guarda la lista en el archivo. No la registra si es null,
     * si no tiene titulo, si su duracion no es mayor a cero, si ya existe una pelicula con
     * el mismo titulo o si no se pudo guardar en el archivo (en ese caso la quita de la lista).
     *
     * @param pelicula pelicula que se quiere registrar
     * @return true si se registro y se guardo, false en caso contrario
     */
    public boolean registrarPelicula(Pelicula pelicula) {
        if (pelicula == null || pelicula.getTitulo() == null ||
            pelicula.getTitulo().trim().isEmpty() ||
            pelicula.getDuracion() <= 0) {
            return false;
        }

        if (buscarPelicula(pelicula.getTitulo()) != null) {
            return false;
        }

        peliculas.add(pelicula);

        if (!archivo.guardarPeliculas(peliculas)) {
            peliculas.remove(pelicula);
            return false;
        }

        return true;
    }

    /**
     * Busca una pelicula registrada por su titulo, sin distinguir entre mayusculas
     * y minusculas.
     *
     * @param titulo titulo de la pelicula que se busca
     * @return la pelicula encontrada, o null si el titulo es null o no existe
     */
    public Pelicula buscarPelicula(String titulo) {
        if (titulo == null) {
            return null;
        }

        for (Pelicula pelicula : peliculas) {
            if (pelicula.getTitulo().equalsIgnoreCase(titulo.trim())) {
                return pelicula;
            }
        }

        return null;
    }

    /**
     * Registra una funcion nueva y guarda la lista en el archivo. No la registra si le falta
     * algun dato (pelicula, sala, nombre de sala, fecha u hora), si la pelicula no tiene
     * duracion valida o no esta registrada, si ya existe una funcion con el mismo
     * identificador, o si se cruza con otra funcion de la misma sala. Entre dos funciones
     * de una misma sala debe haber al menos 30 minutos, contados desde que termina
     * la primera hasta que empieza la siguiente. Si no se pudo guardar en el archivo,
     * la quita de la lista.
     *
     * @param nuevaFuncion funcion que se quiere registrar
     * @return true si se registro y se guardo, false en caso contrario
     */
    public boolean registrarFuncion(Funcion nuevaFuncion) {
        if (nuevaFuncion == null ||
            nuevaFuncion.getPelicula() == null ||
            nuevaFuncion.getSala() == null ||
            nuevaFuncion.getFecha() == null ||
            nuevaFuncion.getHora() == null ||
            nuevaFuncion.getSala().getNombre() == null ||
            nuevaFuncion.getPelicula().getDuracion() <= 0 ||
            buscarPelicula(nuevaFuncion.getPelicula().getTitulo()) == null) {
            return false;
        }

        LocalDateTime inicioNuevo = LocalDateTime.of(
            nuevaFuncion.getFecha(), nuevaFuncion.getHora());

        LocalDateTime finNuevo = inicioNuevo.plusMinutes(
            nuevaFuncion.getPelicula().getDuracion());

        for (Funcion funcion : funciones) {

            if (funcion.getIdentificador().equals(
                    nuevaFuncion.getIdentificador())) {
                return false;
            }

            if (funcion.getSala().getNombre().equalsIgnoreCase(
                    nuevaFuncion.getSala().getNombre())) {

                LocalDateTime inicioExistente = LocalDateTime.of(
                    funcion.getFecha(), funcion.getHora());

                LocalDateTime finExistente = inicioExistente.plusMinutes(
                    funcion.getPelicula().getDuracion());

                boolean hayEspacio =
                    !inicioNuevo.isBefore(finExistente.plusMinutes(30)) ||
                    !inicioExistente.isBefore(finNuevo.plusMinutes(30));

                if (!hayEspacio) {
                    return false;
                }
            }
        }

        funciones.add(nuevaFuncion);

        if (!archivo.guardarFunciones(funciones)) {
            funciones.remove(nuevaFuncion);
            return false;
        }

        return true;
    }

    /**
     * Devuelve las peliculas que tienen al menos una funcion programada, sin repetir
     * ninguna aunque tenga varias funciones.
     *
     * @return lista de peliculas programadas (vacia si no hay funciones)
     */
    public List<Pelicula> listarPeliculasProgramadas() {
        ArrayList<Pelicula> programadas = new ArrayList<Pelicula>();

        for (Funcion funcion : funciones) {
            Pelicula pelicula = funcion.getPelicula();
            boolean encontrada = false;

            for (Pelicula agregada : programadas) {
                if (agregada.getTitulo().equalsIgnoreCase(
                        pelicula.getTitulo())) {
                    encontrada = true;
                    break;
                }
            }

            if (!encontrada) {
                programadas.add(pelicula);
            }
        }

        return programadas;
    }

    /**
     * Devuelve todas las peliculas registradas. Es una copia de la lista, asi que agregar
     * o quitar elementos de ella no afecta a la cartelera.
     *
     * @return lista de peliculas registradas
     */
    public List<Pelicula> listarPeliculas() {
        return new ArrayList<Pelicula>(peliculas);
    }

    /**
     * Devuelve todas las funciones programadas. Es una copia de la lista, asi que agregar
     * o quitar elementos de ella no afecta a la cartelera.
     *
     * @return lista de funciones programadas
     */
    public List<Funcion> listarFuncionesProgramadas() {
        return new ArrayList<Funcion>(funciones);
    }

    /**
     * Guarda en el archivo el estado actual de las funciones. Sirve para conservar cambios
     * hechos a una funcion ya registrada, como los asientos ocupados de su sala.
     *
     * @return true si se guardo correctamente, false si hubo un error
     */
    public boolean guardarCambiosFunciones() {
        return archivo.guardarFunciones(funciones);
    }

}
