import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class HiloOrdenDulceria extends Thread {
    private OrdenDulceria orden;
    private VendedorDulceria vendedor;

    public HiloOrdenDulceria(OrdenDulceria o, VendedorDulceria v) {
        orden = o;
        vendedor = v;
    }

    @Override
    public void run() {
        try {
            // 1. Pausa antes de asignar (20-40s segun PDF, reducido para pruebas)
            Thread.sleep(5000); 
            vendedor.registrarEnHistorial("Asignada: " + orden.getIdOrden());
            
            // 2. Escribir estado "Trabajando..."
            actualizarNotificacion("Estamos trabajando arduamente para que tus alimentos sean deliciosos. Por favor, espera un poco más =D");

            // 3. Pausa antes de preparar
            Thread.sleep(5000);
            
            // 4. Pausa de preparación
            Thread.sleep(5000); 
            
            // 5. Terminar y notificar
            vendedor.registrarEnHistorial("Terminada: " + orden.getIdOrden());
            String mensajeFinal = "Hola, soy " + vendedor.getNombre() + ". Ya está lista tu orden de dulcería. " + java.time.LocalDateTime.now();
            actualizarNotificacion(mensajeFinal);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void actualizarNotificacion(String mensaje) {
        // Se crea un archivo por cliente para que pueda verlo en su menú
        // El nombre del archivo debe coincidir con lo que busca MenuCliente
        // NOTA: Para que esto funcione perfecto, OrdenDulceria debería tener acceso al Cliente dueño.
        // Asumiremos que el ID de la orden empieza con el nick del cliente como lo definiste antes.
        
        String nickCliente = orden.getIdOrden().split("_")[0]; // Asumiendo formato Nick_Fecha
        try (PrintWriter pw = new PrintWriter(new FileWriter("notificaciones_" + nickCliente + ".txt"))) {
            pw.println(mensaje);
        } catch (IOException e) {
            System.err.println("Error escribiendo notificación: " + e.getMessage());
        }
    }
}