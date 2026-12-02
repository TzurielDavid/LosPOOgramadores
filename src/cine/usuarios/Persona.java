package cine;
import java.io.Serializable;

public class Persona implements Serializable{

    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nickname;
    private String contrasena;
    private String correo;
    private String celular;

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
    public String getValidarContrasena(String intento) {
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
    public String getCelular() {
        return celular;
    }
    public void setCelular(String celular) {
        this.celular = celular;
    }
}
