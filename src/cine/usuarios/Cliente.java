package cine;

public class Cliente extends Persona{
    private int edad;
    private String numeroDeTarjeta;

    public Cliente(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, int edad, String numeroDeTarjeta) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular);
        this.edad = edad;
        this.numeroDeTarjeta = numeroDeTarjeta;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getNumeroDeTarjeta() {
        return numeroDeTarjeta;
    }
    public void setNumeroDeTarjeta(String numeroDeTarjeta) {
        this.numeroDeTarjeta = numeroDeTarjeta;
    }
    @Override
    public String tipoUsuario() {
        return "Cliente";
    }
}
