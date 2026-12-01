public class HiloCompraBoleto extends Thread {
    private FuncionCine funcion; private Cliente cliente; private String asiento;
    public HiloCompraBoleto(FuncionCine f, Cliente c, String a){funcion=f;cliente=c;asiento=a;}
    public void run(){
        System.out.println("Procesando compra...");
        try{ Thread.sleep(1500); funcion.venderAsiento(asiento,cliente);
            System.out.println("Compra completada: "+asiento);}catch(Exception e){System.out.println(e.getMessage());}
    }
}
