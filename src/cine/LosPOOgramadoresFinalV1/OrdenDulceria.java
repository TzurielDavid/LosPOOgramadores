import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrdenDulceria {

    private String clave;
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private Combo combo;
    private String estado;
    private LocalDateTime fechaCompra;
    private float total;

    public OrdenDulceria(Cliente cliente, ArrayList<Producto>productos, Combo combo){
        this.cliente = cliente;
        this.productos = new ArrayList<>(productos);
        this.combo = combo;
        this.estado = "PENDIENTE";
        this.fechaCompra = LocalDateTime.now();
        this.total = calcularTotal();
        this.clave = generarClave();
    }

    public String getClave() {
        return clave;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public Combo getCombo() {
        return combo;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    public float getTotal() {
        return total;
    }

    public float calcularTotal() {
        float subtotal = 0.0f;

        if (combo != null) {
            subtotal += combo.calcularPrecio();
        }

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            subtotal += producto.getPrecio();
        }

        return subtotal;
    }

    public String generarClave(){
        String nombreCompleto = cliente.getNombreCompleto();
        String[] nombres = nombreCompleto.split(" ");

        String iniciales = "";

        for(int i = 0; i < nombres.length; i++){
            if(!nombres[i].isEmpty()){
                iniciales += nombres[i].charAt(0);
            }
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd:HHmm");

        String fechaHora = fechaCompra.format(formatter);

        return iniciales + ":" + fechaHora;
    }

    public String getDescripcion() {
        String descripcion = "Orden de Dulcería\n";
        descripcion += "Clave: " + clave + "\n";
        descripcion += "Cliente: " + cliente.getNombreCompleto() + "\n";
        descripcion += "Fecha de Compra: " + fechaCompra.toString() + "\n";
        descripcion += "Estado: " + estado + "\n";

        if (combo != null) {
            descripcion += combo.getDescripcion() + "\n";
        }

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            descripcion += producto.getDescripcion() + "\n";
        }

        descripcion += "Total: $" + total;

        return descripcion;
    }


    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado.equals("PENDIENTE") || nuevoEstado.equals("ASIGNADO") || nuevoEstado.equals("PREPARANDO") || nuevoEstado.equals("LISTO")) {
            this.estado = nuevoEstado;
        }
    }


    public String getResumen() {

        String resumen = "===== ORDEN DE DULCERIA =====\n";

        resumen += "Clave: " + clave + "\n";
        resumen += "Cliente: "
                + cliente.getNombreCompleto() + "\n";
        resumen += "Fecha: " + fechaCompra + "\n";
        resumen += "Estado: " + estado + "\n\n";

        if (combo != null) {
            resumen += combo.getDescripcion() + "\n";
        }

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            resumen += producto.getDescripcion() + "\n";
        }

        resumen += "\nTOTAL: $" + total + "\n";

        return resumen;
    }

}
