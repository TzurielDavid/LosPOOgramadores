/**
 * Clase abstracta que representa a un producto de la dulceria del cine. Guarda el tamano
 * y el precio del producto, y obliga a las clases hijas a indicar su descripcion.
 *
 * @version 1.0
 */

public abstract class Producto {
    /** Tamano del producto. */
    private String tam;
    /** Precio del producto. */
    private float precio = 0.0f;

    /**
     * Metodo constructor que crea un Producto.
     *
     * @param tam tamano del producto
     * @param precio precio del producto
     */
    public Producto(String tam, float precio) {
        this.tam = tam;
        this.precio = precio;
    }

    /**
     * Devuelve el tamano del producto.
     *
     * @return el tamano
     */
    public String getTam() {
        return tam;
    }

    /**
     * Cambia el tamano del producto.
     *
     * @param tam nuevo tamano
     */
    public void setTam(String tam) {
        this.tam = tam;
    }

    /**
     * Devuelve el precio del producto.
     *
     * @return el precio
     */
    public float getPrecio() {
        return precio;
    }

    /**
     * Cambia el precio del producto.
     *
     * @param precio nuevo precio
     */
    public void setPrecio(float precio) {
        this.precio = precio;
    }

    /**
     * Devuelve la descripcion del producto. Las clases hijas lo sobrescriben con su descripcion especifica.
     *
     * @return la descripcion del producto
     */
    public abstract String getDescripcion();
}