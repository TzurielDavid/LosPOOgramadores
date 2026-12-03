import java.util.ArrayList;

public class Combo {

    private String nombre;
    private ArrayList<Producto> productos;
    private float descuento = 0.10f;

    public Combo(String nombre, ArrayList<Producto> productos) {
        this.nombre = nombre;
        this.productos = new ArrayList<>(productos);
        this.descuento = .10f;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public float calcularSubtotal(){
        float subtotal = 0.0f;
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            subtotal += producto.getPrecio();
        }
        return subtotal;
    }

    public float calcularPrecio(){
        float subtotal = calcularSubtotal();
        float precioFinal = subtotal - (subtotal * descuento);
        return precioFinal;

    }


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
