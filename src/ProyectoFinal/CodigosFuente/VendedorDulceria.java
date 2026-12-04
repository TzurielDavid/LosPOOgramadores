/**
 * Clase vendedor de la dulceria. Es clase hija de Empleado
 * y agrega el dia de descanso a los datos de la clase Empleado. Se encarga de preparar
 * las ordenes de dulceria.
 *
 * @version 1.0
 */

public class VendedorDulceria extends Empleado {

    /** Dia de la semana en que descansa el vendedor. */
    private String diaDescanso;

    /**
     * Metodo constructor que crea un VendedorDulceria.
     *
     * @param nombres nombre o nombres de pila
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param nickname nombre de usuario
     * @param contrasena contrasena de la cuenta
     * @param correo correo electronico
     * @param celular numero de celular
     * @param turno turno del vendedor (matutino, vespertino o nocturno)
     * @param diaDescanso dia de la semana en que descansa el vendedor
     */
    public VendedorDulceria(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, String turno, String diaDescanso) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular, turno);
        this.diaDescanso = diaDescanso;
    }

    /**
     * Devuelve el dia de descanso del vendedor.
     *
     * @return el dia de descanso
     */
    public String getDiaDescanso() {
        return diaDescanso;
    }

    /**
     * Cambia el dia de descanso del vendedor.
     *
     * @param diaDescanso nuevo dia de descanso
     */
    public void setDiaDescanso(String diaDescanso) {
        this.diaDescanso = diaDescanso;
    }

    /**
     * Prepara un combo Amix e imprime en pantalla la clave de la orden.
     *
     * @param orden orden de dulceria que se va a preparar
     */
    public void prepararAmix(OrdenDulceria orden) {
        System.out.println("Preparando combo amix...");
        System.out.println("Orden: " + orden.getClave());
    }

    /**
     * Prepara un combo Nachos e imprime en pantalla la clave de la orden.
     *
     * @param orden orden de dulceria que se va a preparar
     */
    public void prepararNachos(OrdenDulceria orden) {
        System.out.println("Preparando combo Nachos...");
        System.out.println("Orden: " + orden.getClave());
    }

    /**
     * Prepara un combo Buen Trio e imprime en pantalla la clave de la orden.
     *
     * @param orden orden de dulceria que se va a preparar
     */
    public void prepararBuenTrio(OrdenDulceria orden) {
        System.out.println("Preparando combo Buen Trio...");
        System.out.println("Orden: " + orden.getClave());
    }

    /**
     * Prepara un combo Que Me Ves e imprime en pantalla la clave de la orden.
     *
     * @param orden orden de dulceria que se va a preparar
     */
    public void prepararQueMeVes(OrdenDulceria orden) {
        System.out.println("Preparando combo Que Me Ves...");
        System.out.println("Orden: " + orden.getClave());
    }

    /**
     * Prepara una orden personalizada e imprime en pantalla la clave de la orden.
     *
     * @param orden orden de dulceria que se va a preparar
     */
    public void prepararPersonalizada(OrdenDulceria orden) {
        System.out.println("Preparando orden personalizada...");
        System.out.println("Orden: " + orden.getClave());
    }

    /**
     * Devuelve el tipo de usuario. Sobrescribe el metodo de la clase padre.
     *
     * @return el texto "Vendedor"
     */
    @Override
    public String getTipoUsuario() {
        return "Vendedor";
    }
}