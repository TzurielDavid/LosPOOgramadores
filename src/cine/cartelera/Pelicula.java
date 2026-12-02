package cine.cartelera;

public class Pelicula {

    private String titulo;
    private String generos;
    private String sinopsis;
    private int duracion;

    public Pelicula() {
        titulo = null;
        generos = null;
        sinopsis = null;
        duracion = 0;
    }

    public Pelicula(String titulo, String generos,
                    String sinopsis, int duracion) {
        this.titulo = titulo;
        this.generos = generos;
        this.sinopsis = sinopsis;
        this.duracion = duracion;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setGeneros(String generos) {
        this.generos = generos;
    }

    public String getGeneros() {
        return generos;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }
}
