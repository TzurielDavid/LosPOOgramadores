import java.util.*;
public class VendedorDulceria extends Empleado{
    private String diaDescanso; private List<String>historial=new ArrayList<>();
    public void setDiaDescanso(String d){diaDescanso=d;}
    public List<String> getHistorialOrdenes(){return historial;}
    public void registrarEnHistorial(String info){historial.add(info);}
}