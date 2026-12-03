public class Palomitas extends Producto {
    private String sabor;


    public Palomitas(String tam, float precio, String sabor){
        super(tam,precio);
        this.sabor = sabor;
    }

    public String getSabor(){
        return sabor;
    }

    public void setSabor(String sabor){
        this.sabor = sabor;
    }

    @Override 
    public String getDescripcion(){
        return "Palomitas de " + getSabor() + " tamaño " + getTam() + " con un precio de $" + getPrecio();
        
    }

}
