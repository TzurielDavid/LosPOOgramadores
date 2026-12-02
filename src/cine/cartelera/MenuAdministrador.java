package cine.cartelera;

import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class MenuAdministrador {

    private GestorCartelera gestor;

    public MenuAdministrador(GestorCartelera gestor) {
        this.gestor = gestor;
    }

    public void mostrar(Scanner entrada) {

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n==============================");
            System.out.println("    MENU DE ADMINISTRADOR");
            System.out.println("==============================");
            System.out.println("1. Registrar pelicula");
            System.out.println("2. Registrar funcion");
            System.out.println("3. Mostrar peliculas");
            System.out.println("4. Mostrar funciones");
            System.out.println("0. Regresar");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine());

                switch (opcion) {
                    case 1:
                        registrarPelicula(entrada);
                        break;

                    case 2:
                        registrarFuncion(entrada);
                        break;

                    case 3:
                        mostrarPeliculas();
                        break;

                    case 4:
                        mostrarFunciones();
                        break;

                    case 0:
                        System.out.println("Regresando al menu principal.");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }
        }
    }

    public void registrarPelicula(Scanner entrada) {

        System.out.println("\nREGISTRO DE PELICULA");

        System.out.print("Titulo: ");
        String titulo = entrada.nextLine();

        System.out.print("Generos: ");
        String generos = entrada.nextLine();

        System.out.print("Sinopsis: ");
        String sinopsis = entrada.nextLine();

        System.out.print("Duracion en minutos: ");

        try {
            int duracion = Integer.parseInt(entrada.nextLine());

            Pelicula pelicula = new Pelicula(
                titulo, generos, sinopsis, duracion
            );

            if (gestor.registrarPelicula(pelicula)) {
                System.out.println("Pelicula registrada correctamente.");
            } else {
                System.out.println("No se pudo registrar la pelicula. Revise los datos o si ya existe.");
            }

        } catch (NumberFormatException e) {
            System.out.println("La duracion debe ser un numero entero.");
        }
    }

    public void registrarFuncion(Scanner entrada) {

        List<Pelicula> peliculas = gestor.listarPeliculas();

        if (peliculas.isEmpty()) {
            System.out.println("Primero debe registrar una pelicula.");
            return;
        }

        System.out.println("\nPELICULAS DISPONIBLES");

        for (int i = 0; i < peliculas.size(); i++) {
            System.out.println((i + 1) + ". " +
                peliculas.get(i).getTitulo());
        }

        System.out.print("Seleccione la pelicula: ");

        try {
            int opcion = Integer.parseInt(entrada.nextLine());

            if (opcion < 1 || opcion > peliculas.size()) {
                System.out.println("Pelicula no valida.");
                return;
            }

            Pelicula pelicula = peliculas.get(opcion - 1);

            System.out.println("\nSALAS DISPONIBLES");
            System.out.println("A");
            System.out.println("B");
            System.out.println("VIP");

            System.out.print("Seleccione la sala: ");
            String nombreSala = entrada.nextLine().trim().toUpperCase();

            int filas;
            int columnas;

            switch (nombreSala) {
                case "A":
                    filas = 5;
                    columnas = 7;
                    break;

                case "B":
                    filas = 5;
                    columnas = 9;
                    break;

                case "VIP":
                    filas = 4;
                    columnas = 6;
                    break;

                default:
                    System.out.println("Sala no valida.");
                    return;
            }

            Sala sala = new Sala(nombreSala, filas, columnas);

            System.out.print("Fecha (AAAA-MM-DD): ");
            LocalDate fecha = LocalDate.parse(entrada.nextLine().trim());

            System.out.print("Hora (HH:MM): ");
            LocalTime hora = LocalTime.parse(entrada.nextLine().trim());

            Funcion funcion = new Funcion(
                pelicula, sala, fecha, hora
            );

            if (gestor.registrarFuncion(funcion)) {
                System.out.println("Funcion registrada correctamente.");
                System.out.println("ID: " + funcion.getIdentificador());
            } else {
                System.out.println("No se pudo registrar la funcion.");
                System.out.println("Revise si existe un conflicto de horario o un registro duplicado.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un numero valido.");

        } catch (DateTimeParseException e) {
            System.out.println("Fecha u hora con formato incorrecto.");
        }
    }

    public void mostrarPeliculas() {

        System.out.println("\nPELICULAS REGISTRADAS");

        List<Pelicula> peliculas = gestor.listarPeliculas();

        if (peliculas.isEmpty()) {
            System.out.println("No hay peliculas registradas.");
        }

        for (Pelicula pelicula : peliculas) {
            System.out.println("\nTitulo: " + pelicula.getTitulo());
            System.out.println("Generos: " + pelicula.getGeneros());
            System.out.println("Duracion: " + pelicula.getDuracion());
            System.out.println("Sinopsis: " + pelicula.getSinopsis());
        }
    }

    public void mostrarFunciones() {

        System.out.println("\nFUNCIONES PROGRAMADAS");

        List<Funcion> funciones = gestor.listarFuncionesProgramadas();

        if (funciones.isEmpty()) {
            System.out.println("No hay funciones registradas.");
        }

        for (Funcion funcion : funciones) {
            funcion.mostrarFuncion();
        }
    }
}
