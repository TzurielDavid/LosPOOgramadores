public class VendedorDulceria extends Empleado{

    private String diaDescanso;

    public VendedorDulceria(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, String turno, String diaDescanso) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular, turno);
        this.diaDescanso = diaDescanso;
    }

    public String getDiaDescanso() {
        return diaDescanso;
    }

    public void setDiaDescanso(String diaDescanso) {
        this.diaDescanso = diaDescanso;
    }

    public void prepararAmix(OrdenDulceria orden) {
        System.out.println("Preparando combo amix...");
        System.out.println("Orden: " + orden.getClave());
    }

    public void prepararNachos(OrdenDulceria orden) {
        System.out.println("Preparando combo Nachos...");
        System.out.println("Orden: " + orden.getClave());
    }

    public void prepararBuenTrio(OrdenDulceria orden) {
        System.out.println("Preparando combo Buen Trio...");
        System.out.println("Orden: " + orden.getClave());
    }

    public void prepararQueMeVes(OrdenDulceria orden) {
        System.out.println("Preparando combo Que Me Ves...");
        System.out.println("Orden: " + orden.getClave());
    }

    public void prepararPersonalizada(OrdenDulceria orden) {
        System.out.println("Preparando orden personalizada...");
        System.out.println("Orden: " + orden.getClave());
    }

    @Override
    public String getTipoUsuario() {
        return "Vendedor";
    }
}