public class GestorPagos {
    private boolean pagoEnproceso;
    private int intervaloProgreso;
    

    public GestorPagos() {
        this.pagoEnproceso = false;
        this.intervaloProgreso = 500;
    }

    public boolean getPagoProceso(){
        return pagoEnproceso;
    }

    public int getIntervaloPogreso(){
        return intervaloProgreso;
    }

    public void setIntervaloProgreso(int intervaloProgreso){
        if(intervaloProgreso>0){
            this.intervaloProgreso = intervaloProgreso;
        }
    }

    public synchronized boolean procesarPago(Cliente cliente,float monto){

        if(cliente == null){
            System.out.println("Error cliente no encontrado");
            return false;
        }

        if(monto < 0){
            System.out.println("Error: monto no valido");
            return false;
        }
        
        pagoEnproceso= true;

        try{
            System.out.println("******Procesando Pago******");
            System.out.println("Cliente: "+ cliente.getNombreCompleto());
            System.out.printf("Total a pagar: $%.2f%n", monto);

            simularTransaccion();

            System.out.println("Pago realizado con exito =)");
            return true;
            
        } 
        catch (Exception e){
            System.out.println("Error al realizar el pago");
            System.out.println(e.getMessage());
            return false;
        }
        finally{
            pagoEnproceso = false;
        }
    }

    public boolean realizarPago(OrdenDulceria orden){

        if(orden == null){
            System.out.println("La orden no existe");
            return false;
        }

        System.out.println("******PagoDulceria******");
        System.out.println("Orden: "+orden.getClave());

        return procesarPago(orden.getCliente(), orden.getTotal());
    }

    protected  void simularTransaccion(){
        System.out.println("Realizando Pago");
        mostrarProgreso();
    }

    protected void mostrarProgreso(){
        int duracionTotal = intervaloProgreso*20;

        BarraProgreso.mostrar(duracionTotal,"Procesando pago");
    }
}
