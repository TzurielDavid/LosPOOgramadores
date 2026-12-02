import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class GestorUsuarios {
    private static final String ARCHIVO_CUENTAS = "cuentas.dat";

    private List<Persona> usuario;
    private GestorArchivos gestorArchivos;

    public GestorUsuarios(GestorArchivos gestorArchivos) {
        this.gestorArchivos = gestorArchivos;
        this.usuario = new ArrayList<>();
        cargarUsuario();
        if (!existeNickname("elAdministrador")) {
            usuario.add(new Administrador("Administrador", "del", "Sistema", "elAdministrador", "3l4dm1n",
                    "administrador@cine.com", "5500000000", "matutino", "entre semana"));
            guardarUsuario();
        }
    }

    public boolean registrarCliente(Cliente cliente) {
        if (existeNickname(cliente.getNickname())) {
            return false;
        }
        usuario.add(cliente);
        guardarUsuario();
        return true;
    }
    public boolean registrarEmpleado(Empleado empleado) {
        if (existeNickname(empleado.getNickname())) {
            return false;
        }
        usuario.add(empleado);
        guardarUsuario();
        return true;
    }
    public Persona autenticar(String nickname, String contrasena) {
        for (int i = 0; i < usuario.size(); i++) {
            Persona cuenta = usuario.get(i);
            if (cuenta.getNickname().equals(nickname) && cuenta.validarContrasena(contrasena)) {
                return cuenta;
            }
        }
        return null;
    }
    public boolean existeNickname(String nickname) {
        for (int i = 0; i < usuario.size(); i++) {
            if (usuario.get(i).getNickname().equals(nickname)) {
                return true;
            }
        }
        return false;
    }

    public void guardarUsuario() {
        Persona[] cuentas = new Persona[usuario.size()];
        for (int i = 0; i < usuario.size(); i++) {
            cuentas[i] = usuario.get(i);
        }
        try {
            ByteArrayOutputStream bytesEnMemoria = new ByteArrayOutputStream();
            ObjectOutputStream flujoDeObjetos = new ObjectOutputStream(bytesEnMemoria);
            flujoDeObjetos.writeObject(cuentas);
            flujoDeObjetos.close();
            gestorArchivos.guardarBytes(ARCHIVO_CUENTAS, bytesEnMemoria.toByteArray());
        } catch (IOException e) {
            System.err.println("No se pudieron guardar las cuentas: " + e.getMessage());
        }
    }

    public void cargarUsuario() {
        usuario = new ArrayList<>();
        byte[] datos = gestorArchivos.leerBytes(ARCHIVO_CUENTAS);
        if (datos == null || datos.length == 0) {
            return;
        }
        try {
            ObjectInputStream flujoDeObjetos = new ObjectInputStream(new ByteArrayInputStream(datos));
            Persona[] cuentas = (Persona[]) flujoDeObjetos.readObject();
            flujoDeObjetos.close();
            for (int i = 0; i < cuentas.length; i++) {
                usuario.add(cuentas[i]);
            }
        } catch (IOException e) {
            System.err.println("No se pudieron leer las cuentas: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("El archivo de cuentas no tiene el formato esperado: " + e.getMessage());
        }
    }
    public List<VendedorDulceria> obtenerVendedores() {
        List<VendedorDulceria> vendedores = new ArrayList<>();
        for (int i = 0; i < usuario.size(); i++) {
            if (usuario.get(i) instanceof VendedorDulceria) {
                vendedores.add((VendedorDulceria) usuario.get(i));
            }
        }
        return vendedores;
    }
}
