public class Refresco extends Producto {
    private String sabor;

    public Refresco(String tam, float precio, String sabor) {
        super(tam, precio);
        this.sabor = sabor;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    @Override
    public String getDescripcion() {
        return "Refresco de " + getSabor() + " tamaño " + getTam() + " con un precio de $" + getPrecio();
    }
}
