public class Nachos extends Producto {

    public Nachos(String tam, float precio){
        super(tam, precio);
    }

    @Override
    public String getDescripcion() {
        return "Nachos tamaño " + getTam() + " con un precio de $" + getPrecio();
    }

}
