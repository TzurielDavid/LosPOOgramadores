/**
 * Clase abstracta que representa a un empleado del cine. Es la clase padre de
 * Administrador y VendedorDulceria y a su vez clase hija de Persona. Agrega el turno a los datos de la clase Persona.
 *
 * @version 1.0
 */

public abstract class Empleado extends Persona{
    /** Turno del empleado: matutino, vespertino o nocturno. */
    private String turno;
    /**
     * Metodo constructor que crea un Empleado.
     *
     * @param nombres nombre o nombres de pila
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param nickname nombre de usuario
     * @param contrasena contrasena de la cuenta
     * @param correo correo electronico
     * @param celular numero de celular
     * @param turno turno del empleado (matutino,vespertino o nocturno)
     */
    public Empleado(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, String turno) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular);
        this.turno = turno;
    }
    /**
     * Devuelve el turno del empleado.
     *
     * @return el turno
     */
    public String getTurno() {
        return turno;
    }
    /**
     * Cambia el turno del empleado.
     *
     * @param turno nuevo turno
     */
    public void setTurno(String turno) {
        this.turno = turno;
    }
    /**
     * Devuelve el tipo de usuario. Las clases hijas lo sobrescriben con su tipo especifico.
     *
     * @return el texto "Empleado"
     */
    @Override
    public abstract String getTipoUsuario();
}
