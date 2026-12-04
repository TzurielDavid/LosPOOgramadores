import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
/** Guarda las ordenes de dulceria y sus notificaciones en ArchivosAplicacion. */
public class GestorNotificaciones {
    private final File carpeta;
    public GestorNotificaciones() { carpeta = new File("ArchivosAplicacion"); carpeta.mkdirs(); }
    /** Registra la compra y crea la notificacion de espera antes de iniciar la preparacion. */
    public synchronized boolean registrarOrden(OrdenDulceria orden) {
        if (orden == null || orden.getCliente() == null) return false;
        try {
            Files.writeString(new File(carpeta, "ordenes_" + orden.getCliente().getNickname() + ".txt").toPath(),
                    orden.getClave() + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            actualizarNotificacion(orden.getClave(),
                "Estamos trabajando arduamente para que tus alimentos sean deliciosos. Por favor, espera un poco más =D");
            return true;
        } catch (IOException e) {
            System.err.println("Error al registrar orden: " + e.getMessage());
            return false;
        }
    }
    /** Sobrescribe la notificacion del pedido, sin afectar a otras ordenes. */
    public synchronized void actualizarNotificacion(String clave, String mensaje) throws IOException {
        if (clave == null || !clave.matches("[\\p{L}0-9:_-]+")) throw new IOException("Clave invalida");
        Files.writeString(new File(carpeta, "notificacion_" + clave.replace(":", "_") + ".txt").toPath(), mensaje,
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
    public List<String> listarOrdenes(Cliente cliente) {
        if (cliente == null) return Collections.emptyList();
        File archivo = new File(carpeta, "ordenes_" + cliente.getNickname() + ".txt");
        if (!archivo.exists()) return Collections.emptyList();
        try {
            List<String> result = new ArrayList<>();
            for (String clave : Files.readAllLines(archivo.toPath(), StandardCharsets.UTF_8))
                if (!clave.isBlank()) result.add(clave.trim());
            return result;
        } catch (IOException e) { System.err.println(e.getMessage()); return Collections.emptyList(); }
    }
    /**
     * Lee el archivo de comprobantes de boletos del cliente (boletos_NICKNAME.txt, generado por
     * MenuBoletos al comprar) y devuelve una lista con una entrada por cada compra de funcion.
     * Cada entrada es una lista de texto cuyo primer elemento es el encabezado de la compra
     * (pelicula, fecha, hora, sala y total) y cuyos demas elementos son las claves de cada boleto
     * (InicialesDelTitulo:AAAAMMDD:hhmm:Sala:Asiento).
     *
     * @param cliente cliente que consulta sus compras
     * @return lista de compras; vacia si el cliente no ha comprado boletos
     */
    public List<List<String>> listarComprasBoletos(Cliente cliente) {
        List<List<String>> compras = new ArrayList<>();
        if (cliente == null) return compras;
        File archivo = new File(carpeta, "boletos_" + cliente.getNickname() + ".txt");
        if (!archivo.exists()) return compras;
        try {
            List<String> actual = null;
            for (String linea : Files.readAllLines(archivo.toPath(), StandardCharsets.UTF_8)) {
                linea = linea.trim();
                if (linea.startsWith("Pelicula:")) {
                    actual = new ArrayList<>();
                    actual.add(linea);
                    compras.add(actual);
                } else if (linea.startsWith("Boleto:") && actual != null) {
                    actual.add(linea.substring("Boleto:".length()).trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al consultar los boletos: " + e.getMessage());
        }
        return compras;
    }
    public String consultarNotificacion(String clave) {
        if (clave == null || !clave.matches("[\\p{L}0-9:_-]+")) return "Clave de orden no valida.";
        File archivo = new File(carpeta, "notificacion_" + clave.replace(":", "_") + ".txt");
        if (!archivo.exists()) return "No hay notificaciones para la orden " + clave;
        try { return Files.readString(archivo.toPath(), StandardCharsets.UTF_8); }
        catch (IOException e) { return "Error al leer la notificacion: " + e.getMessage(); }
    }
}
