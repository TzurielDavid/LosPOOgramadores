/**
 * Clase que representa una pelicula de la cartelera del cine. Guarda su titulo, sus generos,
 * su sinopsis y su duracion.
 *
 * @version 1.0
 */

public class Pelicula {

    /** Titulo de la pelicula. */
    private String titulo;
    /** Generos de la pelicula, escritos en un solo texto. */
    private String generos;
    /** Sinopsis de la pelicula. */
    private String sinopsis;
    /** Duracion de la pelicula en minutos. */
    private int duracion;

    /**
     * Metodo constructor que crea una Pelicula con todos sus datos.
     *
     * @param titulo titulo de la pelicula
     * @param generos generos de la pelicula
     * @param sinopsis sinopsis de la pelicula
     * @param duracion duracion de la pelicula en minutos
     */
    public Pelicula(String titulo, String generos,
                    String sinopsis, int duracion) {
        this.titulo = titulo;
        this.generos = generos;
        this.sinopsis = sinopsis;
        this.duracion = duracion;
    }

    /**
     * Cambia el titulo de la pelicula.
     *
     * @param titulo nuevo titulo
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Devuelve el titulo de la pelicula.
     *
     * @return el titulo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Cambia los generos de la pelicula.
     *
     * @param generos nuevos generos
     */
    public void setGeneros(String generos) {
        this.generos = generos;
    }

    /**
     * Devuelve los generos de la pelicula.
     *
     * @return los generos
     */
    public String getGeneros() {
        return generos;
    }

    /**
     * Cambia la sinopsis de la pelicula.
     *
     * @param sinopsis nueva sinopsis
     */
    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    /**
     * Devuelve la sinopsis de la pelicula.
     *
     * @return la sinopsis
     */
    public String getSinopsis() {
        return sinopsis;
    }

    /**
     * Cambia la duracion de la pelicula.
     *
     * @param duracion nueva duracion en minutos
     */
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    /**
     * Devuelve la duracion de la pelicula.
     *
     * @return la duracion en minutos
     */
    public int getDuracion() {
        return duracion;
    }
}