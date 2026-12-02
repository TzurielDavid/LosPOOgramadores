package cine.cartelera;

public class Sala {

    private String nombre;
    private String[][] asientos;

    public Sala() {
        nombre = null;
        asientos = new String[0][0];
    }

    public Sala(String nombre, int filas, int columnas) {
        this.nombre = nombre;
        asientos = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                asientos[i][j] = "" + (char) ('A' + i) + (j + 1);
            }
        }
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String[][] getAsientos() {
        return asientos;
    }

    public boolean ocuparAsiento(String codigo) {
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                if (asientos[i][j].equalsIgnoreCase(codigo)) {
                    asientos[i][j] = "X";
                    return true;
                }
            }
        }
        return false;
    }

    public void mostrarAsientos() {
        System.out.println("\nSala: " + nombre);
        System.out.println("Ocupados: X");

        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                System.out.print("[" + asientos[i][j] + "] ");
            }
            System.out.println();
        }
    }
}
