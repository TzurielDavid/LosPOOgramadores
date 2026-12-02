import java.util.List;
import java.util.Scanner;

public class MenuFuncionesCliente {

    // Códigos ANSI para decorar los textos y encabezados en consola
    public static final String RESET = "\u001B[0m";
    public static final String FONDO_AZUL = "\u001B[44m";
    public static final String TEXTO_BLANCO_NEGRITA = "\u001B[1;97m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";

    public void mostrar(Scanner scanner, GestorCartelera gestorCartelera) {
        String entrada;

        // Bucle para repetir el menú hasta que el cliente decida regresar o salir
        do {
            System.out.println("\n" + FONDO_AZUL + TEXTO_BLANCO_NEGRITA + " FUNCIONES PROGRAMADAS " + RESET);

            // Se obtiene la lista de películas programadas desde la clase GestorCartelera de tus compañeros
            List<Pelicula> peliculasProgramadas = gestorCartelera.listarPeliculasProgramadas();

            // Si la lista está vacía, avisa; si tiene películas, las enumera con título y géneros
            if (peliculasProgramadas.isEmpty()) {
                System.out.println("No hay películas con funciones programadas.");
            } else {
                for (int i = 0; i < peliculasProgramadas.size(); i++) {
                    Pelicula p = peliculasProgramadas.get(i);
                    System.out.println((i + 1) + ". " + p.getTitulo() + " - " + p.getGeneros());
                }
            }

            // Seleccionar 0 para finalizar el código totalmente o 'Regresar' para volver al menú principal
            System.out.println(ROJO + "Presiona: 0 para salir" + RESET);
            System.out.println("Escribe el número de la película o la palabra: REGRESAR para volver al menú principal:");

            // Guarda lo escrito por el usuario eliminando espacios al inicio y al final
            entrada = scanner.nextLine().trim();

            // Permite regresar al menú principal del cliente
            if (entrada.equalsIgnoreCase("Regresar")) {
                System.out.println("Regresando al menú principal del cliente...");
                break;
            } else if (entrada.equals("0")) {
                // Cierra definitivamente toda la aplicación
                System.out.println("Saliendo del programa...");
                System.exit(0);
            }

            // Manejo de excepciones por si el usuario ingresa texto en lugar de un número
            try {
                int seleccion = Integer.parseInt(entrada);

                // Valida que el número elegido esté dentro del rango de películas mostradas
                if (seleccion >= 1 && seleccion <= peliculasProgramadas.size()) {
                    Pelicula peliculaElegida = peliculasProgramadas.get(seleccion - 1);
                    mostrarCaracteristicas(scanner, peliculaElegida);
                } else {
                    System.out.println("Número fuera de rango. Elige entre 1 y " + peliculasProgramadas.size() + ".");
                }
            } catch (NumberFormatException errorDeFormato) {
                // Excepción NumberFormatException cuando el usuario escribe algo que no es un número ni 'Regresar'
                System.out.println("Entrada no válida. Escribe un número de la lista o 'Regresar'.");
            }

        } while (true);
    }

    private void mostrarCaracteristicas(Scanner scanner, Pelicula pelicula) {
        // Encabezado resaltado en verde
        System.out.println("\n" + VERDE + "--- CARACTERÍSTICAS DE LA FUNCIÓN ---" + RESET);

        // Se usan los getters de la clase Pelicula acordados en el UML del equipo
        System.out.println("Título: " + pelicula.getTitulo());
        System.out.println("Géneros: " + pelicula.getGeneros());
        System.out.println("Duración: " + pelicula.getDuracion() + " min");
        System.out.println("Sinopsis: " + pelicula.getSinopsis());

        // Pausa hasta que el usuario presione ENTER para regresar a la lista
        System.out.println("\nPresiona ENTER para regresar a la lista de películas...");
        scanner.nextLine();
    }
}
