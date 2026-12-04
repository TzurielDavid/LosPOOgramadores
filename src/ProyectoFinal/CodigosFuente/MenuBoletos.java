import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.*;
import java.util.*;

//Consulta cartelera y realiza compras para funciones reales. 
public class MenuBoletos {

    private GestorCartelera gestorCartelera;
    private double precioBoleto = 75.0;

    public MenuBoletos(GestorCartelera gestor) {
        this.gestorCartelera = gestor;
    }

    public GestorCartelera getGestorCartelera() {
        return gestorCartelera;
    }

    public void setGestorCartelera(GestorCartelera g) {
        gestorCartelera = g;
    }

    public double getPrecioBoleto() {
        return precioBoleto;
    }

    public void setPrecioBoleto(double precio) {
        if (precio > 0) {
            precioBoleto = precio;
        }
    }

    //Lista peliculas con funcion, y muestra informacion completa al elegir una. 
    public void mostrarPeliculasProgramadas(Scanner scanner) {
        List<Pelicula> peliculas = gestorCartelera.listarPeliculasProgramadas();

        while (true) {
            System.out.println("\n=== PELICULAS PROGRAMADAS ===");

            if (peliculas.isEmpty()) {
                System.out.println("No hay peliculas programadas.");
                return;
            }

            for (int i = 0; i < peliculas.size(); i++) {
                System.out.println((i + 1) + ". " + peliculas.get(i).getTitulo() + " | " + peliculas.get(i).getGeneros());
            }

            System.out.print("Numero o Regresar: ");
            String dato = scanner.nextLine().trim();

            if (dato.equalsIgnoreCase("Regresar") || dato.equals("0")) {
                return;
            }

            try {
                int num = Integer.parseInt(dato);

                if (num < 1 || num > peliculas.size()) {
                    System.out.println("Fuera de rango");
                    continue;
                }

                Pelicula p = peliculas.get(num - 1);
                System.out.println("Titulo: " + p.getTitulo()
                        + "\nGeneros: " + p.getGeneros()
                        + "\nDuracion: " + String.format("%02d:%02d", p.getDuracion() / 60, p.getDuracion() % 60)
                        + "\nSinopsis: " + p.getSinopsis());
                System.out.println("Presiona ENTER para regresar a la lista...");
                scanner.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero o Regresar.");
            }
        }
    }

    //Selecciona fecha, funcion y asientos; cobra y registra cada boleto. */
    public void realizarCompra(Scanner scanner, Cliente cliente) {
        if (cliente == null) {
            System.out.println("Inicia sesion como cliente.");
            return;
        }

        LocalDate fecha;
        System.out.print("Fecha de compra (AAAA-MM-DD, o 0 para regresar): ");
        String dato = scanner.nextLine().trim();

        if (dato.equals("0")) {
            return;
        }

        try {
            fecha = LocalDate.parse(dato);
        } catch (java.time.DateTimeException e) {
            System.out.println("Fecha invalida.");
            return;
        }

        List<Funcion> funciones = new ArrayList<>();
        for (Funcion f : gestorCartelera.listarFuncionesProgramadas()) {
            if (f.getFecha().equals(fecha)) {
                funciones.add(f);
            }
        }

        if (funciones.isEmpty()) {
            System.out.println("No hay funciones en esa fecha.");
            return;
        }

        System.out.println("\n=== FUNCIONES DEL " + fecha + " ===");
        for (int i = 0; i < funciones.size(); i++) {
            Funcion f = funciones.get(i);
            System.out.println((i + 1) + ". " + f.getPelicula().getTitulo()
                    + " | " + f.getPelicula().getGeneros()
                    + " | " + f.getHora()
                    + " | Sala " + f.getSala().getNombre());
        }

        System.out.print("Numero de funcion (0 para cancelar): ");
        int seleccion;

        try {
            seleccion = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Numero invalido");
            return;
        }

        if (seleccion == 0) {
            return;
        }

        if (seleccion < 1 || seleccion > funciones.size()) {
            System.out.println("Funcion invalida");
            return;
        }

        Funcion funcion = funciones.get(seleccion - 1);
        Sala sala = funcion.getSala();

        synchronized (sala) {
            List<String> elegidos;

            while (true) {
                sala.mostrarAsientos();
                System.out.print("Asientos separados por espacios (ejemplo H7 H8 H9; 0 para cancelar): ");
                String linea = scanner.nextLine().trim().toUpperCase();

                if (linea.equals("0")) {
                    return;
                }

                elegidos = new ArrayList<>(Arrays.asList(linea.split("\\s+")));

                if (linea.isBlank() || new HashSet<>(elegidos).size() != elegidos.size()) {
                    System.out.println("Asientos repetidos o vacios.");
                    continue;
                }

                boolean validos = true;
                for (String asiento : elegidos) {
                    if (!sala.estaDisponible(asiento)) {
                        validos = false;
                        break;
                    }
                }

                if (validos) {
                    break;
                }

                System.out.println("Algun asiento no existe o ya fue vendido. Intenta de nuevo.");
            }

            double total = elegidos.size() * precioBoleto;
            System.out.printf("Total a pagar: $%.2f%n", total);
            System.out.print("Confirmar (s/n): ");

            if (!scanner.nextLine().trim().equalsIgnoreCase("s")) {
                System.out.println("Compra cancelada.");
                return;
            }

            // El pago se procesa en dos hilos concurrentes.
            boolean pagado = ProcesoPagoConcurrente.procesar("boletos");

            if (!pagado) {
                System.out.println("Pago no completado.");
                return;
            }

            for (String codigo : elegidos) {
                sala.ocuparAsiento(codigo);
            }

            if (!gestorCartelera.guardarCambiosFunciones()) {
                System.out.println("AVISO: no se pudieron guardar los asientos; revisa el archivo de funciones.");
                return;
            }

            StringBuilder resumen = new StringBuilder("Pelicula: " + funcion.getPelicula().getTitulo()
                    + " | Fecha: " + funcion.getFecha()
                    + " | Hora: " + funcion.getHora()
                    + " | Sala: " + sala.getNombre()
                    + " | Total: $" + String.format("%.2f", total) + "\n");

            for (String codigo : elegidos) {
                resumen.append("Boleto: ").append(funcion.getIdentificador()).append(":").append(codigo).append("\n");
            }

            try {
                Path carpeta = Paths.get("ArchivosAplicacion");
                Files.createDirectories(carpeta);
                Files.writeString(
                        carpeta.resolve("boletos_" + cliente.getNickname() + ".txt"),
                        resumen.toString() + "\n",
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.APPEND
                );
            } catch (IOException e) {
                System.err.println("No se guardo el comprobante: " + e.getMessage());
            }

            System.out.println("\n=== COMPRA EXITOSA ===\n" + resumen);

            if (!Boolean.getBoolean("cine.pruebas")) {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}