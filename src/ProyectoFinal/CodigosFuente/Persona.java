import java.io.Serializable;

/**
 * Clase abstracta que representa a cualquier persona con una cuenta en el sistema del cine.
 * Es la clase padre de las clases Cliente y Empleado. Guarda los datos personales y la
 * contrasena, y obliga a las clases hijas a indicar su tipo de usuario.
 * Implementa Serializable para que los objetos de las clases hijas se puedan convertir
 * en flujos de bytes y guardar en archivos con mayor facilidad.
 *
 * @version 1.0
 */

public abstract class Persona implements Serializable {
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
    /** Numero de celular de la persona. */
    private String celular;

    /**
     * Metodo constructor que crea una persona con todos sus datos.
     *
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

    /**
     * Devuelve el nombre de usuario.
     *
     * @return el nickname
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * Cambia el nombre de usuario.
     *
     * @param nickname nuevo nombre de usuario
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    /**
     * Devuelve el nombre completo de la persona (nombres, apellido paterno y apellido materno).
     *
     * @return el nombre completo
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidoPaterno + " " + apellidoMaterno;
    }

    /**
     * Valida si la contrasena escrita coincide con la de la cuenta.
     *
     * @param intento contrasena que se quiere comprobar
     * @return true si coincide con la contrasena de la cuenta, false en caso contrario
     */
    public boolean validarContrasena(String intento) {
        return contrasena.equals(intento);
    }

    /**
     * Cambia la contrasena de la cuenta.
     *
     * @param contrasena nueva contrasena
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * Devuelve el tipo de usuario. Las clases hijas lo sobrescriben con su tipo especifico.
     *
     * @return el tipo de usuario de la clase hija
     */
    public abstract String getTipoUsuario();

    /**
     * Devuelve las iniciales de la persona: primera letra de los nombres,
     * del apellido paterno y del apellido materno.
     *
     * @return las iniciales
     */
    public String getIniciales() {
        StringBuilder iniciales = new StringBuilder();
        iniciales.append(nombres.charAt(0));
        iniciales.append(apellidoPaterno.charAt(0));
        iniciales.append(apellidoMaterno.charAt(0));
        return iniciales.toString();
    }

    /**
     * Devuelve el nombre o nombres de pila.
     *
     * @return los nombres
     */
    public String getNombres() {
        return nombres;
    }

    /**
     * Cambia el nombre o nombres de pila.
     *
     * @param nombres nuevos nombres
     */
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    /**
     * Devuelve el apellido paterno.
     *
     * @return el apellido paterno
     */
    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    /**
     * Cambia el apellido paterno.
     *
     * @param apellidoPaterno nuevo apellido paterno
     */
    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    /**
     * Devuelve el apellido materno.
     *
     * @return el apellido materno
     */
    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    /**
     * Cambia el apellido materno.
     *
     * @param apellidoMaterno nuevo apellido materno
     */
    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    /**
     * Devuelve el correo electronico.
     *
     * @return el correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Cambia el correo electronico.
     *
     * @param correo nuevo correo electronico
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Devuelve el numero de celular.
     *
     * @return el numero de celular
     */
    public String getCelular() {
        return celular;
    }

    /**
     * Cambia el numero de celular.
     *
     * @param celular nuevo numero de celular
     */
    public void setCelular(String celular) {
        this.celular = celular;
    }
}
