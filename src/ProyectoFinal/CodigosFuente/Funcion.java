import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa una funcion de cine. Guarda la pelicula que se proyecta, la sala,
 * la fecha y la hora, y genera un identificador unico a partir de esos datos. El
 * identificador se actualiza automaticamente cada vez que se cambia alguno de ellos.
 *
 * @version 1.0
 */

public class Funcion {

    /** Pelicula que se proyecta en la funcion. */
    private Pelicula pelicula;
    /** Sala donde se proyecta la funcion. */
    private Sala sala;
    /** Fecha de la funcion. */
    private LocalDate fecha;
    /** Hora de inicio de la funcion. */
    private LocalTime hora;
    /** Identificador de la funcion: iniciales del titulo, fecha, hora y nombre de la sala. */
    private String identificador;

    /**
     * Metodo constructor que crea una Funcion con todos sus datos y genera su identificador.
     *
     * @param pelicula pelicula que se proyecta
     * @param sala sala donde se proyecta
     * @param fecha fecha de la funcion
     * @param hora hora de inicio de la funcion
     */
    public Funcion(Pelicula pelicula, Sala sala,
                   LocalDate fecha, LocalTime hora) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.fecha = fecha;
        this.hora = hora;
        generarIdentificador();
    }

    /**
     * Genera el identificador de la funcion con el formato INICIALES:yyyyMMdd:HHmm:SALA, donde
     * las iniciales son las primeras letras de cada palabra del titulo de la pelicula
     * (por ejemplo "SV:20261203:1530:A"). Si falta la pelicula, la sala, la fecha o la hora,
     * deja el identificador en null.
     */
    public void generarIdentificador() {
        if (pelicula == null || sala == null ||
            fecha == null || hora == null) {
            identificador = null;
            return;
        }

        String[] palabras = pelicula.getTitulo().trim().split("\\s+");
        String iniciales = "";

        for (int i = 0; i < palabras.length; i++) {
            if (!palabras[i].isEmpty()) {
                iniciales += palabras[i].substring(0, 1).toUpperCase();
            }
        }

        DateTimeFormatter formatoFecha =
            DateTimeFormatter.ofPattern("yyyyMMdd");

        DateTimeFormatter formatoHora =
            DateTimeFormatter.ofPattern("HHmm");

        identificador = iniciales + ":" +
                        fecha.format(formatoFecha) + ":" +
                        hora.format(formatoHora) + ":" +
                        sala.getNombre();
    }

    /**
     * Devuelve la pelicula de la funcion.
     *
     * @return la pelicula
     */
    public Pelicula getPelicula() {
        return pelicula;
    }

    /**
     * Cambia la pelicula de la funcion y vuelve a generar el identificador.
     *
     * @param pelicula nueva pelicula
     */
    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
        generarIdentificador();
    }

    /**
     * Devuelve la sala de la funcion.
     *
     * @return la sala
     */
    public Sala getSala() {
        return sala;
    }

    /**
     * Cambia la sala de la funcion y vuelve a generar el identificador.
     *
     * @param sala nueva sala
     */
    public void setSala(Sala sala) {
        this.sala = sala;
        generarIdentificador();
    }

    /**
     * Devuelve la fecha de la funcion.
     *
     * @return la fecha
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Cambia la fecha de la funcion y vuelve a generar el identificador.
     *
     * @param fecha nueva fecha
     */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
        generarIdentificador();
    }

    /**
     * Devuelve la hora de inicio de la funcion.
     *
     * @return la hora
     */
    public LocalTime getHora() {
        return hora;
    }

    /**
     * Cambia la hora de inicio de la funcion y vuelve a generar el identificador.
     *
     * @param hora nueva hora
     */
    public void setHora(LocalTime hora) {
        this.hora = hora;
        generarIdentificador();
    }

    /**
     * Devuelve el identificador de la funcion.
     *
     * @return el identificador, o null si a la funcion le faltan datos
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Muestra en pantalla los datos de la funcion: pelicula, sala, fecha, hora
     * e identificador.
     */
    public void mostrarFuncion() {
        System.out.println("\nFuncion programada");
        System.out.println("Pelicula: " + pelicula.getTitulo());
        System.out.println("Sala: " + sala.getNombre());
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("ID: " + identificador);
    }
}