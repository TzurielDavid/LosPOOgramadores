package cine;

public class Administrador extends Persona{
    private String tipoDeJornada;

    public Administrador(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, 
        String celular, String turno, String tipoDeJornada) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular, turno);
        this.tipoDeJornada = tipoDeJornada;
    }
    public String getTipoDeJornada() {
        return tipoDeJornada;
    }
    public void setTipoDeJornada(String tipoDeJornada) {
        this.tipoDeJornada = tipoDeJornada;
    }
    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }
}
