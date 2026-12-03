package cine.cartelera;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorCartelera {

    private ArrayList<Pelicula> peliculas;
    private ArrayList<Funcion> funciones;
    private ArchivoCartelera archivo;

    public GestorCartelera() {
        archivo = new ArchivoCartelera();
        peliculas = archivo.cargarPeliculas();
        funciones = archivo.cargarFunciones(peliculas);
    }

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

    public List<Pelicula> listarPeliculas() {
        return new ArrayList<Pelicula>(peliculas);
    }

    public List<Funcion> listarFuncionesProgramadas() {
        return new ArrayList<Funcion>(funciones);
    }

    public boolean guardarCambiosFunciones() {
        return archivo.guardarFunciones(funciones);
    }

}
