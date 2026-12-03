public class HiloCompraBoleto extends Thread{

    private Funcion funcion;
    private Cliente cliente;
    private String asiento;

    public HiloCompraBoleto(Funcion funcion, Cliente cliente, String asiento){
        this.funcion = funcion;
        this.cliente = cliente;
        this.asiento = asiento;
    }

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
