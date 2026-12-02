package cine.cartelera;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Funcion {

    private Pelicula pelicula;
    private Sala sala;
    private LocalDate fecha;
    private LocalTime hora;
    private String identificador;

    public Funcion() {
        pelicula = null;
        sala = null;
        fecha = null;
        hora = null;
        identificador = null;
    }

    public Funcion(Pelicula pelicula, Sala sala,
                   LocalDate fecha, LocalTime hora) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.fecha = fecha;
        this.hora = hora;
        generarIdentificador();
    }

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

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
        generarIdentificador();
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
        generarIdentificador();
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
        generarIdentificador();
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
        generarIdentificador();
    }

    public String getIdentificador() {
        return identificador;
    }

    public void mostrarFuncion() {
        System.out.println("\nFuncion programada");
        System.out.println("Pelicula: " + pelicula.getTitulo());
        System.out.println("Sala: " + sala.getNombre());
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("ID: " + identificador);
    }
}
