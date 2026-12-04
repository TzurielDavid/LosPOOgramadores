/**
 * Clase que representa a un cliente del cine. Es clase hija de Persona y agrega
 * la edad y el numero de tarjeta del cliente a los datos de la clase Persona.
 *
 * @version 1.0
 */

public class Cliente extends Persona {

    /** Edad del cliente. */
    private int edad;
    /** Numero de tarjeta del cliente, usado para pagar sus compras. */
    private String numeroDeTarjeta;

    /**
     * Metodo constructor que crea un Cliente.
     *
     * @param nombres nombre o nombres de pila
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param nickname nombre de usuario
     * @param contrasena contrasena de la cuenta
     * @param correo correo electronico
     * @param celular numero de celular
     * @param edad edad del cliente
     * @param numeroDeTarjeta numero de tarjeta del cliente
     */
    public Cliente(String nombres, String apellidoPaterno, String apellidoMaterno, String nickname, String contrasena, String correo, String celular, int edad, String numeroDeTarjeta) {
        super(nombres, apellidoPaterno, apellidoMaterno, nickname, contrasena, correo, celular);
        this.edad = edad;
        this.numeroDeTarjeta = numeroDeTarjeta;
    }

    /**
     * Devuelve la edad del cliente.
     *
     * @return la edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Cambia la edad del cliente.
     *
     * @param edad nueva edad
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Devuelve el numero de tarjeta del cliente.
     *
     * @return el numero de tarjeta
     */
    public String getNumeroDeTarjeta() {
        return numeroDeTarjeta;
    }

    /**
     * Cambia el numero de tarjeta del cliente.
     *
     * @param numeroDeTarjeta nuevo numero de tarjeta
     */
    public void setNumeroDeTarjeta(String numeroDeTarjeta) {
        this.numeroDeTarjeta = numeroDeTarjeta;
    }

    /**
     * Devuelve el tipo de usuario. Sobrescribe el metodo de la clase padre.
     *
     * @return el texto "Cliente"
     */
    @Override
    public String getTipoUsuario() {
        return "Cliente";
    }
}
