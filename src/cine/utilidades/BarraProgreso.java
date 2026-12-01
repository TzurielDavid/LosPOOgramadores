package utilidades;

public class BarraProgreso {
  public static void mostrar(int duracionTotalMs, String mensaje) {
    // VARIABLES
    int bloques = 20; // bloques de progreso en la barra
    int tiempoPorBloque = duracionTotalMs / bloques;

    System.out.print(mensaje + "\n[");

    for (int i = 0; i <= bloques; i++) {
      int porcentaje = (i * 100) / bloques;
      StringBuilder barra = new StringBuilder();

      // dibujar la barra
      for (int j = 0; j < bloques; j++) {
        if (j < i) {
          barra.append("=");
        } else if {
          barra.append(">");
        } else {
          barra.append(" ");
        }
      }

      System.out.print("\r[" + barra + "] " + porcentaje + "%"); // r sobrescribe líneas

      try {
        Thread.sleep(tiempoPorBloque);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.out.println("\nProgreso interrumpido.");
        return;
      }
    }
    
    System.out.println("\n");
  }
}
