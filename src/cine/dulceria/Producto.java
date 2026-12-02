public abstract class Producto {
    private String tam;    
    private float precio = 0.0f;

    public Producto(String tam, float precio) {
        this.tam = tam;
        this.precio = precio;
    }

    public String getTam() {
        return tam;
    }

    public void setTam(String tam) {
        this.tam = tam;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public abstract String getDescripcion();
}
