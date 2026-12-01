package cine.usuarios;
import java.io.Serializable;

public class Persona implements Serializable{

    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nickname;
    private String contrasenia;
    private String correo;
    private String celular;

    public Persona(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasenia, String correo, String celular) {
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nickname = nickname;
        this.contrasena = contrasenia;
        this.correo = correo;
        this.celular = celular;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidoPaterno + " " + apellidoMaterno;
    }
    public String getIniciales() {
        return nombre.charAt(0) + "" + apellidoPaterno.charAt(0) + "" + apellidoMaterno.charAt(0);
    }
    public String getTipoUsuario(){
        return "Persona";
    }
    public String getNombres() {
        return nombre;
    }
    public void setNombres(String nombres) {
        this.nombre = nombres;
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
    public String getNickname() {
        return nickname;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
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
