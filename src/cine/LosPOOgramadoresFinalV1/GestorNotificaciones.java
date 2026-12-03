
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class GestorNotificaciones {

    private File carpeta;

    public GestorNotificaciones() {
        this.carpeta = new File("ArchivosAplicacion");

        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }

    // LISTAR LAS ORDENES DE UN CLIENTE
    public List<String> listarOrdenes(Cliente cliente) {

        List<String> claves = new ArrayList<>();

        if (cliente == null) {
            return claves;
        }

        File archivo = new File(
                carpeta,
                "ordenes_" + cliente.getNickname() + ".txt"
        );

        if (!archivo.exists()) {
            return claves;
        }

        try {
            for (String linea : Files.readAllLines(archivo.toPath())) {
                String clave = linea.trim();

                if (!clave.isEmpty()) {
                    claves.add(clave);
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Error al consultar las ordenes: "
                    + e.getMessage()
            );
        }

        return claves;
    }

    // CONSULTAR UNA NOTIFICACION
    public String consultarNotificacion(String clave) {

        if (clave == null || clave.trim().isEmpty()) {
            return "Clave de orden no valida.";
        }

        File archivo = new File(
                carpeta,
                "notificacion_" + clave + ".txt"
        );

        if (!archivo.exists()) {
            return "No hay notificaciones para la orden " + clave;
        }

        try {
            return Files.readString(archivo.toPath());

        } catch (IOException e) {
            return "Error al leer la notificacion: "
                    + e.getMessage();
        }
    }
}
