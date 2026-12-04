/**
 * Clase que muestra una barra de progreso en la consola. Dibuja una barra de 20 bloques
 * que se va llenando con el paso del tiempo, junto con el porcentaje completado. Se usa
 * para simular procesos como el pago de una compra.
 *
 * @version 1.0
 */

public class BarraProgreso {
  /**
   * Muestra en la consola una barra de progreso que avanza hasta el 100%. La barra tiene
   * 20 bloques y el tiempo total se reparte en partes iguales entre ellos. Se redibuja
   * en la misma linea usando el caracter "\r". Si el hilo es interrumpido mientras espera,
   * muestra un aviso y termina antes de llegar al 100%.
   *
   * @param duracionTotalMs duracion total de la barra en milisegundos
   * @param mensaje texto que se muestra arriba de la barra
   */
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
        } else if (j == i) {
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