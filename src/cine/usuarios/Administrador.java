package cine.usuarios;
/**
 * Empleado que administra el sistema: da de alta peliculas y funciones y registra cuentas de
 * empleados. Agrega el tipo de jornada a los datos de la clase Empleado.
 *
 * @version 1.0
 */
public class Administrador extends Empleado {

    /** Tipo de administrador. */
    private String tipoDeJornada;
    /**
     * Metodo constructor que crea un Administrador
     *
     * @param nombres nombre o nombres de pila
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param nickname nombre de usuario
     * @param contrasena contrasena de la cuenta
     * @param correo correo electronico
     * @param celular numero de celular
     * @param turno turno del administrador
     * @param tipoJornada tipo de administrador
     */
    public Administrador(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname,
                         String contrasena, String correo, String celular, String turno, String tipoJornada) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular, turno);
        this.tipoDeJornada = tipoJornada;
    }
    /**
     * Devuelve el tipo de jornada del administrador.
     *
     * @return "fin de semana" o "entre semana"
     */
    public String getTipoJornada() {
        return tipoDeJornada;
    }
    /**
     * Cambia el tipo de jornada del administrador.
     *
     * @param tipoJornada nuevo tipo de jornada
     */
    public void setTipoJornada(String tipoJornada) {
        this.tipoDeJornada = tipoJornada;
    }
    /**
     * Devuelve el tipo de usuario.
     *
     * @return el texto "Administrador"
     */
    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }
}
