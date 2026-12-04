/**
 * Clase que simula en segundo plano la compra de un boleto. Es un hilo (hija de Thread)
 * que recibe la funcion, el cliente y el asiento que quiere comprar, espera un momento
 * y trata de ocupar el asiento en la sala de la funcion.
 *
 * @version 1.0
 */

public class HiloCompraBoleto extends Thread{

    /** Funcion para la que se compra el boleto. */
    private Funcion funcion;
    /** Cliente que compra el boleto. */
    private Cliente cliente;
    /** Codigo del asiento que se quiere comprar (por ejemplo "A1"). */
    private String asiento;

    /**
     * Metodo constructor que crea un HiloCompraBoleto.
     *
     * @param funcion funcion para la que se compra el boleto
     * @param cliente cliente que compra el boleto
     * @param asiento codigo del asiento que se quiere comprar
     */
    public HiloCompraBoleto(Funcion funcion, Cliente cliente, String asiento){
        this.funcion = funcion;
        this.cliente = cliente;
        this.asiento = asiento;
    }

    /**
     * Ejecuta la compra del boleto. Espera 1.5 segundos para simular el procesamiento y
     * trata de ocupar el asiento en la sala de la funcion. Si lo logra, imprime que la compra
     * fue exitosa; si no, avisa que el asiento no esta disponible. Si ocurre un error,
     * imprime el mensaje.
     */
    @Override
    public void run(){

        System.out.println("Procesando compras.....");

        try{
            Thread.sleep(1500);

            if(funcion.getSala().ocuparAsiento(asiento)){
                System.out.println("Compra exitosa para el cliente: " + cliente.getNickname() + " en la funcion: " + funcion.getIdentificador() + " Asiento: " + asiento);
            } else {
                System.out.println("El asiento no está disponible.");
            }
        }
        catch (Exception e){
            System.out.println("Error al procesar la compra: " + e.getMessage());
        }
    }




}
