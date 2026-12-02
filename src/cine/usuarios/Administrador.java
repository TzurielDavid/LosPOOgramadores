public class Administrador extends Empleado {
    private String tipoDeJornada;
    
    public Administrador(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname,
                         String contrasena, String correo, String celular, String turno, String tipoJornada) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular, turno);
        this.tipoDeJornada = tipoJornada;
    }
    public String getTipoJornada() {
        return tipoDeJornada;
    }
     public void setTipoJornada(String tipoJornada) {
        this.tipoDeJornada = tipoJornada;
    }
    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }
}
