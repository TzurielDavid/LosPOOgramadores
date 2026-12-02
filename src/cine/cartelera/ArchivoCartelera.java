package cine.cartelera;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ArchivoCartelera {

    private String carpeta;

    public ArchivoCartelera() {
        carpeta = "datos";
        new File(carpeta).mkdirs();
    }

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

                Sala sala = new Sala(nombreSala, filas, columnas);
                String[][] asientos = sala.getAsientos();

                for (int f = 0; f < filas; f++) {
                    if (asientosGuardados[f].length != columnas) {
                        throw new IOException("Matriz de asientos invalida.");
                    }

                    for (int c = 0; c < columnas; c++) {
                        asientos[f][c] = asientosGuardados[f][c];
                    }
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
