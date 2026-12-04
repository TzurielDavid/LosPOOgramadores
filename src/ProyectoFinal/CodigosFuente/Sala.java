/**
 * Clase que representa una sala del cine. Guarda el nombre de la sala
 * Los asientos ocupados se marcan con una "X".
 *
 * @version 1.0
 */

public class Sala {

    /** Nombre de la sala. */
    private String nombre;
    /** Matriz de asientos; cada posicion guarda el codigo del asiento o "X" si esta ocupado. */
    private String[][] asientos;

    /**
     * Metodo constructor que crea una Sala vacia, sin nombre y sin asientos.
     */
    public Sala() {
        nombre = null;
        asientos = new String[0][0];
    }

    /**
     * Metodo constructor que crea una Sala con su nombre y la cantidad de filas y columnas
     * indicadas. Cada asiento recibe como codigo la letra de su fila seguida
     * del numero de su columna, empezando en 1.
     *
     * @param nombre nombre de la sala
     * @param filas cantidad de filas de asientos
     * @param columnas cantidad de columnas de asientos
     */
    public Sala(String nombre, int filas, int columnas) {
        this.nombre = nombre;
        asientos = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                asientos[i][j] = "" + (char) ('A' + i) + (j + 1);
            }
        }
    }

    /**
     * Cambia el nombre de la sala.
     *
     * @param nombre nuevo nombre
     */
    /** Crea la distribucion reglamentaria de cada sala. */
    public static Sala crearSalaCine(String nombre) {
        int filas = nombre.equalsIgnoreCase("VIP") ? 8 : 10;
        int columnas = nombre.equalsIgnoreCase("A") ? 15 : nombre.equalsIgnoreCase("VIP") ? 6 : 7;
        Sala sala = new Sala(nombre, filas, columnas);
        if (nombre.equalsIgnoreCase("B")) {
            sala.asientos = new String[10][];
            for (int f = 0; f < 10; f++) {
                int ancho = f < 4 ? 7 : 15;
                sala.asientos[f] = new String[ancho];
                for (int c = 0; c < ancho; c++) sala.asientos[f][c] = "" + (char)('A' + f) + (c + 1);
            }
        }
        return sala;
    }
    /** Comprueba un asiento sin cambiarlo. */
    public synchronized boolean estaDisponible(String codigo) {
        for (String[] fila : asientos) for (String asiento : fila)
            if (asiento.equalsIgnoreCase(codigo)) return true;
        return false;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el nombre de la sala.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la matriz de asientos de la sala.
     *
     * @return la matriz de asientos
     */
    public String[][] getAsientos() {
        return asientos;
    }

    /**
     * Ocupa el asiento con el codigo indicado, marcandolo con una "X".
     * @param codigo codigo del asiento que se quiere ocupar
     * @return true si encontro el asiento y lo ocupo, false si el codigo no existe
     */
    public synchronized boolean ocuparAsiento(String codigo) {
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

    /**
     * Muestra en pantalla el nombre de la sala y el mapa de asientos, donde los ocupados
     * aparecen como "X".
     */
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