/**
 * Clase que representa unas palomitas de la dulceria del cine. Es clase hija de Producto
 * y agrega el sabor a los datos de la clase Producto.
 *
 * @version 1.0
 */

public class Palomitas extends Producto {
    /** Sabor de las palomitas. */
    private String sabor;

    /**
     * Metodo constructor que crea unas Palomitas.
     *
     * @param tam tamano de las palomitas
     * @param precio precio de las palomitas
     * @param sabor sabor de las palomitas
     */
    public Palomitas(String tam, float precio, String sabor){
        super(tam,precio);
        this.sabor = sabor;
    }

    /**
     * Devuelve el sabor de las palomitas.
     *
     * @return el sabor
     */
    public String getSabor(){
        return sabor;
    }

    /**
     * Cambia el sabor de las palomitas.
     *
     * @param sabor nuevo sabor
     */
    public void setSabor(String sabor){
        this.sabor = sabor;
    }

    /**
     * Devuelve la descripcion de las palomitas con su sabor, tamano y precio.
     * Sobrescribe el metodo de la clase padre.
     *
     * @return el texto con la descripcion de las palomitas
     */
    @Override
    public String getDescripcion(){
        return "Palomitas de " + getSabor() + " tamaño " + getTam() + " con un precio de $" + getPrecio();

    }

}
