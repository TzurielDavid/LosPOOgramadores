import java.util.Scanner;
public class MenuDulceria {
    private SistemaCine sistema; 
    private VendedorDulceria vendedor; 
    private Scanner sc=new Scanner(System.in);
    public MenuDulceria(SistemaCine s,VendedorDulceria v){sistema=s;vendedor=v;}
    public void mostrar(){
        int op;
        do{
            System.out.println("1. Ver historial\n2. Salir");
            op=sc.nextInt(); sc.nextLine();
            if(op==1) vendedor.getHistorialOrdenes().forEach(System.out::println);
        }while(op!=2);
    }
}
