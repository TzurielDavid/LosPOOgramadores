import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Clase que representa una orden de la dulceria del cine. Guarda al cliente que la hizo,
 * los productos y el combo (opcional) que compro, su estado, la fecha de compra, el total
 * a pagar y una clave que la identifica.
 *
 * @version 1.0
 */

public class OrdenDulceria {

    /** Clave que identifica la orden (iniciales del cliente, fecha y hora de la compra). */
    private String clave;
    /** Cliente que hizo la orden. */
    private Cliente cliente;
    /** Lista de productos sueltos de la orden. */
    private ArrayList<Producto> productos;
    /** Combo de la orden, o null si no incluye ninguno. */
    private Combo combo;
    /** Estado de la orden: PENDIENTE, ASIGNADO, PREPARANDO o LISTO. */
    private String estado;
    /** Fecha y hora en que se hizo la compra. */
    private LocalDateTime fechaCompra;
    /** Total a pagar por la orden. */
    private float total;

    /**
     * Metodo constructor que crea una OrdenDulceria. Guarda una copia de la lista de productos,
     * deja la orden en estado PENDIENTE, toma la fecha y hora actuales, y calcula el total
     * y la clave de la orden.
     *
     * @param cliente cliente que hace la orden
     * @param productos lista de productos sueltos de la orden
     * @param combo combo de la orden (puede ser null si no lleva combo)
     */
    public OrdenDulceria(Cliente cliente, ArrayList<Producto>productos, Combo combo){
        this.cliente = cliente;
        this.productos = new ArrayList<>(productos);
        this.combo = combo;
        this.estado = "PENDIENTE";
        this.fechaCompra = LocalDateTime.now();
        this.total = calcularTotal();
        this.clave = generarClave();
    }

    /**
     * Devuelve la clave de la orden.
     *
     * @return la clave
     */
    public String getClave() {
        return clave;
    }

    /**
     * Devuelve el cliente que hizo la orden.
     *
     * @return el cliente
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Devuelve la lista de productos sueltos de la orden.
     *
     * @return la lista de productos
     */
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    /**
     * Devuelve el combo de la orden.
     *
     * @return el combo, o null si la orden no incluye ninguno
     */
    public Combo getCombo() {
        return combo;
    }

    /**
     * Devuelve el estado actual de la orden.
     *
     * @return el estado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Devuelve la fecha y hora en que se hizo la compra.
     *
     * @return la fecha de compra
     */
    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    /**
     * Devuelve el total a pagar por la orden.
     *
     * @return el total
     */
    public float getTotal() {
        return total;
    }

    /**
     * Calcula el total de la orden sumando el precio del combo (con su descuento, si hay combo)
     * y el precio de cada producto suelto.
     *
     * @return el total de la orden
     */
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

    /**
     * Genera la clave de la orden con las iniciales del nombre completo del cliente,
     * seguidas de la fecha y hora de la compra con el formato yyyyMMdd:HHmm.
     *
     * @return la clave generada
     */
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

    /**
     * Devuelve la descripcion de la orden: clave, cliente, fecha, estado, combo (si hay),
     * productos y total.
     *
     * @return el texto con la descripcion de la orden
     */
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

    /**
     * Cambia el estado de la orden. Solo acepta los estados PENDIENTE, ASIGNADO,
     * PREPARANDO y LISTO; si recibe otro valor, el estado no cambia.
     *
     * @param nuevoEstado nuevo estado de la orden
     */
    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado.equals("PENDIENTE") || nuevoEstado.equals("ASIGNADO") || nuevoEstado.equals("PREPARANDO") || nuevoEstado.equals("LISTO")) {
            this.estado = nuevoEstado;
        }
    }

    /**
     * Devuelve un resumen de la orden con formato de ticket: clave, cliente, fecha,
     * estado, combo (si hay), productos y total.
     *
     * @return el texto con el resumen de la orden
     */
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