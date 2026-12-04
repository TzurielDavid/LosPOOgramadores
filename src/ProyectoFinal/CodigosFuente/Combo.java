import java.util.ArrayList;

/**
 * Clase que representa un combo de la dulceria del cine. Un combo tiene un nombre y
 * agrupa varios productos, y aplica un descuento del 10% sobre la suma de sus precios.
 *
 * @version 1.0
 */

public class Combo {

    /** Nombre del combo. */
    private String nombre;
    /** Lista de productos que incluye el combo. */
    private ArrayList<Producto> productos;
    /** Descuento que se aplica al combo (0.10 equivale al 10%). */
    private float descuento = 0.10f;

    /**
     * Metodo constructor que crea un Combo. Guarda una copia de la lista de productos recibida
     * y le asigna un descuento del 10%.
     *
     * @param nombre nombre del combo
     * @param productos lista de productos que incluye el combo
     */
    public Combo(String nombre, ArrayList<Producto> productos) {
        this.nombre = nombre;
        this.productos = new ArrayList<>(productos);
        this.descuento = .10f;
    }

    /**
     * Devuelve el nombre del combo.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del combo.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la lista de productos del combo.
     *
     * @return la lista de productos
     */
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    /**
     * Cambia la lista de productos del combo.
     *
     * @param productos nueva lista de productos
     */
    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    /**
     * Calcula el subtotal del combo, es decir, la suma de los precios de sus productos
     * sin aplicar el descuento.
     *
     * @return el subtotal
     */
    public float calcularSubtotal(){
        float subtotal = 0.0f;
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            subtotal += producto.getPrecio();
        }
        return subtotal;
    }

    /**
     * Calcula el precio final del combo aplicando el descuento al subtotal.
     *
     * @return el precio final con descuento
     */
    public float calcularPrecio(){
        float subtotal = calcularSubtotal();
        float precioFinal = subtotal - (subtotal * descuento);
        return precioFinal;

    }

    /**
     * Devuelve la descripcion del combo: su nombre, la descripcion de cada producto,
     * el subtotal, el descuento y el total.
     *
     * @return el texto con la descripcion del combo
     */
    public String getDescripcion(){
        String descripcion = "Combo: " + nombre + "\n";

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            descripcion += producto.getDescripcion() + "\n";
        }

        descripcion += "Subtotal: $" + calcularSubtotal() + "\n";
        descripcion += "Descuento: 10%\n";
        descripcion += "Total: $" + calcularPrecio();

        return descripcion;
    }


}