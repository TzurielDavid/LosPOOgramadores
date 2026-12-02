import java.util.List;
import java.util.Scanner;
import cine.cartelera.GestorCartelera;
import cine.cartelera.Pelicula;

public class CarteleraDisponible {

    // Codigos ANSI para decorar
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_AZUL = "\u001B[44m";
    public static final String TEXTO_BLANCO_NEGRITA = "\u001B[1;97m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";

    public void mostrar(Scanner scanner, GestorCartelera gestorCartelera) {
        if (gestorCartelera == null) {
            System.out.println("No hay gestor de cartelera disponible.");
            return;
        }

        String entrada;

        // Bucle para repetir el menu hasta que el cliente decida regresar o salir
        do {
            System.out.println("\n" + FONDO_AZUL + TEXTO_BLANCO_NEGRITA + " FUNCIONES PROGRAMADAS " + RESET);

            // Se obtiene la lista de peliculas programadas desde la clase GestorCartelera
            List<Pelicula> peliculasProgramadas = gestorCartelera.listarPeliculasProgramadas();

            // Si la lista esta vacia, avisa. si tiene peliculas, las enumera con titulo y generos
            if (peliculasProgramadas.isEmpty()) {
                System.out.println("No hay peliculas con funciones programadas.");
            } else {
                for (int i = 0; i < peliculasProgramadas.size(); i++) {
                    Pelicula p = peliculasProgramadas.get(i);
                    System.out.println((i + 1) + ". " + p.getTitulo() + " - " + p.getGeneros());
                }
            }

            // Seleccionar 0 para finalizar el codigo totalmente o 'Regresar' para volver al menu principal
            System.out.println(ROJO + "Presiona: 0 para salir" + RESET);
            System.out.println("Escribe el numero de la pelicula o la palabra: REGRESAR para volver al menu principal:");

            // Guarda lo escrito por el usuario eliminando espacios al inicio y al final
            entrada = scanner.nextLine().trim();

            // Condicion para regresar o salir definitivamente
            if (entrada.equalsIgnoreCase("Regresar")) {
                System.out.println("Regresando al menu principal del cliente...");
                break;
            } else if (entrada.equals("0")) {
                // Cierra definitivamente toda la aplicacion
                System.out.println("Saliendo del programa...");
                System.exit(0);
            }

            // Manejo de excepciones por si el usuario ingresa texto en lugar de un numero
            try {
                int seleccion = Integer.parseInt(entrada);

                // Valida que el numero elegido este dentro del rango de peliculas mostradas
                if (seleccion >= 1 && seleccion <= peliculasProgramadas.size()) {
                    Pelicula peliculaElegida = peliculasProgramadas.get(seleccion - 1);
                    mostrarCaracteristicas(scanner, peliculaElegida);
                } else {
                    System.out.println("Numero fuera de rango. Elige entre 1 y " + peliculasProgramadas.size() + ".");
                }
            } catch (NumberFormatException errorDeFormato) {
                // Excepcion NumberFormatException cuando el usuario escribe algo que no es un numero ni 'Regresar'
                System.out.println("Entrada no valida. Escribe un numero de la lista o 'Regresar'.");
            }

        } while (true);
    }

    // -- INICIO DE PANTALLA DE CARACTERISTICAS DE PELICULAS--
    private void mostrarCaracteristicas(Scanner scanner, Pelicula pelicula) {
        System.out.println("\n" + VERDE + "--- CARACTERISTICAS DE LA FUNCION ---" + RESET);

        // Se usan los getters de la clase Pelicula
        System.out.println("Titulo: " + pelicula.getTitulo());
        System.out.println("Generos: " + pelicula.getGeneros());
        System.out.println("Duracion: " + pelicula.getDuracion() + " min");
        System.out.println("Sinopsis: " + pelicula.getSinopsis());

        // Pausa hasta que el usuario presione ENTER para regresar a la lista
        System.out.println("\nPresiona ENTER para regresar a la lista de peliculas...");
        scanner.nextLine();
    }
}
