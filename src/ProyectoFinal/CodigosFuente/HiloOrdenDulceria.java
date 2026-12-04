import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;
/** Prepara pedidos de forma asincrona y guarda historial y notificaciones. */
public class HiloOrdenDulceria extends Thread {
    private final OrdenDulceria orden;
    private final VendedorDulceria vendedor;
    private final GestorNotificaciones notificaciones;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyyMMdd:HHmm");
    public HiloOrdenDulceria(OrdenDulceria o, VendedorDulceria v) {
        this(o,v,new GestorNotificaciones());
    }
    public HiloOrdenDulceria(OrdenDulceria o, VendedorDulceria v, GestorNotificaciones n) {
        orden=o; vendedor=v; notificaciones=n;
        setName("Pedido-" + o.getClave());
    }
    @Override public void run() {
        try {
            guardarHistorial("Orden: " + orden.getClave() + " | Compra: " + orden.getFechaCompra().format(FORMATO)
                + " | Tipo: " + (orden.getCombo()==null ? "Personalizada" : orden.getCombo().getNombre()));
            esperar(20,40);
            orden.actualizarEstado("ASIGNADO");
            guardarHistorial("Asignada: " + orden.getClave());
            esperar(20,30);
            orden.actualizarEstado("PREPARANDO");
            guardarHistorial("Inicio de preparacion: " + orden.getClave());
            if (orden.getCombo() == null) vendedor.prepararPersonalizada(orden);
            else {
                switch (orden.getCombo().getNombre().toLowerCase()) {
                    case "amix": vendedor.prepararAmix(orden); break;
                    case "nachos": vendedor.prepararNachos(orden); break;
                    case "buen trio": vendedor.prepararBuenTrio(orden); break;
                    case "que me ves": vendedor.prepararQueMeVes(orden); break;
                    default: vendedor.prepararPersonalizada(orden);
                }
            }
            esperar(10,15);
            orden.actualizarEstado("LISTO");
            guardarHistorial("Terminada: " + orden.getClave());
            String mensaje = "Hola, soy " + vendedor.getNombreCompleto()
                + ". Ya está lista tu orden de dulcería. Puedes pasar a recogerla en la fila de dulcería para ventas de la app. "
                + LocalDateTime.now().format(FORMATO);
            notificaciones.actualizarNotificacion(orden.getClave(), mensaje);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Preparacion interrumpida: " + orden.getClave());
        } catch (IOException e) { System.err.println("Error de notificacion: " + e.getMessage()); }
    }
    private void esperar(int minimoSeg, int maximoSeg) throws InterruptedException {
        int segundos = ThreadLocalRandom.current().nextInt(minimoSeg, maximoSeg + 1);
        // Pruebas automatizadas: java -Dcine.pruebas=true, no usar durante la demostracion.
        Thread.sleep(Boolean.getBoolean("cine.pruebas") ? 20 : segundos * 1000L);
    }
    private void guardarHistorial(String mensaje) {
        try {
            File carpeta = new File("ArchivosAplicacion"); carpeta.mkdirs();
            File archivo = new File(carpeta, "historial_" + vendedor.getNickname() + ".txt");
            Files.writeString(archivo.toPath(), LocalDateTime.now().format(FORMATO) + " - " + mensaje + System.lineSeparator(),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) { System.err.println("Error historial: " + e.getMessage()); }
    }
}
