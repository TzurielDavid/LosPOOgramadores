/**
 * Clase que representa un refresco de la dulceria del cine. Es clase hija de Producto
 * y agrega el sabor a los datos de la clase Producto.
 *
 * @version 1.0
 */

public class Refresco extends Producto {

    /** Sabor del refresco. */
    private String sabor;

    /**
     * Metodo constructor que crea un Refresco.
     *
     * @param tam tamano del refresco
     * @param precio precio del refresco
     * @param sabor sabor del refresco
     */
    public Refresco(String tam, float precio, String sabor) {
        super(tam, precio);
        this.sabor = sabor;
    }

    /**
     * Devuelve el sabor del refresco.
     *
     * @return el sabor
     */
    public String getSabor() {
        return sabor;
    }

    /**
     * Cambia el sabor del refresco.
     *
     * @param sabor nuevo sabor
     */
    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    /**
     * Devuelve la descripcion del refresco con su sabor, tamano y precio.
     * Sobrescribe el metodo de la clase padre.
     *
     * @return el texto con la descripcion del refresco
     */
    @Override
    public String getDescripcion() {
        return "Refresco de " + getSabor() + " tamaño " + getTam() + " con un precio de $" + getPrecio();
    }
}