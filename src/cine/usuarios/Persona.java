import java.io.Serializable;
/**
 * Clase abstracta que representa a cualquier persona con una cuenta en el sistema del cine.
 * Es la clase padre de las clases Cliente y Empleado. Guarda los datos personales y la
 * contrasena, y obliga a las clases hijas a indicar su tipo de usuario.
 *
 * @version 1.0
 */
public abstract class Persona implements Serializable{
    /** Nombre(s) de la persona. */
    private String nombres;
    /** Apellido paterno de la persona. */
    private String apellidoPaterno;
    /** Apellido materno de la persona. */
    private String apellidoMaterno;
    /** Nombre de usuario con el que la persona inicia sesion. */
    private String nickname;
    /** Contrasena de la cuenta. */
    private String contrasena;
    /** Correo electronico de la persona. */
    private String correo;
    /** Numero de celular */
    private String celular;
    
    /** 
    *Metodo constructor que crea una persona con todos sus datos
    * @param nombres nombre o nombres de pila
    * @param apellidoPaterno apellido paterno
    * @param apellidoMaterno apellido materno
    * @param nickname nombre de usuario
    * @param contrasena contrasena de la cuenta
    * @param correo correo electronico
    * @param celular numero de celular
    */
    public Persona(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular) {
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nickname = nickname;
        this.contrasena = contrasena;
        this.correo = correo;
        this.celular = celular;
    }
    public String getNickname() {
        return nickname;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    public String getNombreCompleto() {
        return nombres + " " + apellidoPaterno + " " + apellidoMaterno;
    }
    public boolean getValidarContrasena(String intento) {
        return contrasena.equals(intento);
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    public abstract String getTipoUsuario();
    public String getIniciales(){
        StringBuilder iniciales = new StringBuilder();
        iniciales.append(nombres.charAt(0));
        iniciales.append(apellidoPaterno.charAt(0));
        iniciales.append(apellidoMaterno.charAt(0));
        return iniciales.toString();
    }
    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public String getApellidoPaterno() {
        return apellidoPaterno;
    }
    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }
    public String getApellidoMaterno() {
        return apellidoMaterno;
    }
    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    /**
     * Devuelve el numero de celular.
     *
     * @return el celular
     */
    public String getCelular() {
        return celular;
    }
    /**
     * Cambia el numero de celular.
     *
     * @param celular nuevo celular
     */
    public void setCelular(String celular) {
        this.celular = celular;
    }
}
