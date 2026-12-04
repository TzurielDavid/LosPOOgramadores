/**
 * Clase que representa unos nachos de la dulceria del cine. Es clase hija de Producto
 * y no agrega datos nuevos a los de la clase Producto.
 *
 * @version 1.0
 */

public class Nachos extends Producto {

    /**
     * Metodo constructor que crea unos Nachos.
     *
     * @param tam tamano de los nachos
     * @param precio precio de los nachos
     */
    public Nachos(String tam, float precio){
        super(tam, precio);
    }

    /**
     * Devuelve la descripcion de los nachos con su tamano y precio.
     * Sobrescribe el metodo de la clase padre.
     *
     * @return el texto con la descripcion de los nachos
     */
    @Override
    public String getDescripcion() {
        return "Nachos tamaño " + getTam() + " con un precio de $" + getPrecio();
    }

}