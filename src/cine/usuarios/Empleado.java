package cine;

public abstract class Empleado extends Persona{
    private String turno;
    public Empleado(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, String turno) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular);
        this.turno = turno;
    }
    public String getTurno() {
        return turno;
    }
    public void setTurno(String turno) {
        this.turno = turno;
    }
    @Override
    public String getTipoUsuario() {
        return "Empleado";
    }
}
