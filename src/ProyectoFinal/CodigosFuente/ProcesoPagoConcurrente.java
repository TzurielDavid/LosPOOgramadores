import java.util.concurrent.atomic.AtomicBoolean;
/** Ejecuta en paralelo simulacion bancaria y barra de progreso cada 500 ms. */
public class ProcesoPagoConcurrente {
    public static boolean procesar(String concepto) {
        AtomicBoolean terminado=new AtomicBoolean(false);
        AtomicBoolean exito=new AtomicBoolean(false);
        Thread banco=new Thread(() -> {
            try {
                String[] etapas={"estableciendo conexión con el banco", "haciendo el cargo correspondiente", "transacción finalizada"};
                for(String etapa:etapas) {
                    System.out.println(etapa);
                    Thread.sleep(Boolean.getBoolean("cine.pruebas") ? 20 : 2000 + java.util.concurrent.ThreadLocalRandom.current().nextInt(3001));
                }
                exito.set(true);
            } catch(InterruptedException e) { Thread.currentThread().interrupt(); }
            finally { terminado.set(true); }
        }, "Banco-"+concepto);
        Thread barra=new Thread(() -> {
            System.out.print("Progreso: ");
            try {
                while(!terminado.get()) {
                    System.out.print("■");System.out.flush();
                    Thread.sleep(Boolean.getBoolean("cine.pruebas") ? 5 : 500);
                }
                System.out.println();
            } catch(InterruptedException e) { Thread.currentThread().interrupt(); }
        }, "Barra-"+concepto);
        banco.start();barra.start();
        try {banco.join();barra.join();} catch(InterruptedException e) {
            banco.interrupt();barra.interrupt();Thread.currentThread().interrupt();return false;
        }
        return exito.get();
    }
}
