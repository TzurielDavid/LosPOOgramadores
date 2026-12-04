/**
 * Clase que se encarga de procesar los pagos del cine. Valida al cliente y el monto,
 * simula la transaccion mostrando una barra de progreso y avisa si el pago se realizo
 * con exito. Tambien permite pagar directamente una orden de la dulceria.
 *
 * @version 1.0
 */

public class GestorPagos {
    /** Indica si hay un pago procesandose en este momento. */
    private boolean pagoEnproceso;
    /** Intervalo base de la barra de progreso, en milisegundos. */
    private int intervaloProgreso;

    /**
     * Metodo constructor que crea un GestorPagos. Empieza sin ningun pago en proceso
     * y con un intervalo de progreso de 500 milisegundos.
     */
    public GestorPagos() {
        this.pagoEnproceso = false;
        this.intervaloProgreso = 500;
    }

    /**
     * Indica si hay un pago en proceso.
     *
     * @return true si hay un pago procesandose, false en caso contrario
     */
    public boolean getPagoProceso(){
        return pagoEnproceso;
    }

    /**
     * Devuelve el intervalo de progreso de la barra.
     *
     * @return el intervalo en milisegundos
     */
    public int getIntervaloPogreso(){
        return intervaloProgreso;
    }

    /**
     * Cambia el intervalo de progreso de la barra. Solo acepta valores mayores a cero;
     * si recibe otro valor, el intervalo no cambia.
     *
     * @param intervaloProgreso nuevo intervalo en milisegundos
     */
    public void setIntervaloProgreso(int intervaloProgreso){
        if(intervaloProgreso>0){
            this.intervaloProgreso = intervaloProgreso;
        }
    }

    /**
     * Procesa el pago de un cliente. Valida que el cliente exista y que el monto no sea
     * negativo, simula la transaccion y marca el pago como en proceso mientras dura.
     * Es synchronized para que no se procesen dos pagos al mismo tiempo.
     *
     * @param cliente cliente que realiza el pago
     * @param monto cantidad a pagar
     * @return true si el pago se realizo con exito, false si hubo un error
     */
    public synchronized boolean procesarPago(Cliente cliente,float monto){

        if(cliente == null){
            System.out.println("Error cliente no encontrado");
            return false;
        }

        if(monto <= 0 || !Float.isFinite(monto)){
            System.out.println("Error: monto no valido");
            return false;
        }

        pagoEnproceso= true;

        try{
            System.out.println("******Procesando Pago******");
            System.out.println("Cliente: "+ cliente.getNombreCompleto());
            System.out.printf("Total a pagar: $%.2f%n", monto);

            if (!ProcesoPagoConcurrente.procesar("dulceria")) return false;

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

    /**
     * Realiza el pago de una orden de la dulceria, cobrando su total al cliente que la hizo.
     *
     * @param orden orden de dulceria que se va a pagar
     * @return true si el pago se realizo con exito, false si la orden no existe o el pago fallo
     */
    public boolean realizarPago(OrdenDulceria orden){

        if(orden == null){
            System.out.println("La orden no existe");
            return false;
        }

        System.out.println("******PagoDulceria******");
        System.out.println("Orden: "+orden.getClave());

        return procesarPago(orden.getCliente(), orden.getTotal());
    }

    /**
     * Simula la transaccion del pago mostrando una barra de progreso.
     * Las clases hijas pueden sobrescribirlo.
     */
    public  void simularTransaccion(){
        System.out.println("Realizando Pago");
        mostrarProgreso();
    }

    /**
     * Muestra la barra de progreso del pago. Su duracion total es el intervalo de progreso
     * multiplicado por 20.
     */
    public void mostrarProgreso(){
        int duracionTotal = intervaloProgreso*20;

        BarraProgreso.mostrar(duracionTotal,"Procesando pago");
    }
}