import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que administra las cuentas de usuario del cine (clientes, empleados y administrador).
 * Permite registrar cuentas, buscar nicknames, autenticar usuarios al iniciar sesion y
 * obtener la lista de vendedores. Las cuentas se guardan y se cargan de un archivo usando
 * un GestorArchivos. Si no existe la cuenta del administrador, la crea al iniciar.
 *
 * @version 1.0
 */

public class GestorUsuarios {
    /** Nombre del archivo donde se guardan las cuentas. */
    private static final String ARCHIVO_CUENTAS = "cuentas.dat";

    /** Lista con todas las cuentas registradas en el sistema. */
    private List<Persona> usuario;
    /** Gestor que lee y escribe los bytes del archivo de cuentas. */
    private GestorArchivos gestorArchivos;

    /**
     * Metodo constructor que crea un GestorUsuarios. Carga las cuentas guardadas y, si no
     * existe la cuenta del administrador (nickname "elAdministrador"), la crea y guarda.
     *
     * @param gestorArchivos gestor que lee y escribe el archivo de cuentas
     */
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

    /**
     * Registra un cliente nuevo y guarda las cuentas en el archivo. No lo registra si su
     * nickname ya esta en uso.
     *
     * @param cliente cliente que se quiere registrar
     * @return true si se registro, false si el nickname ya existe
     */
    public boolean registrarCliente(Cliente cliente) {
        if (existeNickname(cliente.getNickname())) {
            return false;
        }
        usuario.add(cliente);
        guardarUsuario();
        return true;
    }

    /**
     * Registra un empleado nuevo y guarda las cuentas en el archivo. No lo registra si su
     * nickname ya esta en uso.
     *
     * @param empleado empleado que se quiere registrar
     * @return true si se registro, false si el nickname ya existe
     */
    public boolean registrarEmpleado(Empleado empleado) {
        if (existeNickname(empleado.getNickname())) {
            return false;
        }
        usuario.add(empleado);
        guardarUsuario();
        return true;
    }

    /**
     * Busca la cuenta que coincida con el nickname y la contrasena recibidos.
     *
     * @param nickname nombre de usuario
     * @param contrasena contrasena de la cuenta
     * @return la cuenta encontrada, o null si el nickname o la contrasena no coinciden
     */
    public Persona autenticar(String nickname, String contrasena) {
        for (int i = 0; i < usuario.size(); i++) {
            Persona cuenta = usuario.get(i);
            if (cuenta.getNickname().equals(nickname) && cuenta.validarContrasena(contrasena)) {
                return cuenta;
            }
        }
        return null;
    }

    /**
     * Revisa si ya existe una cuenta con el nickname indicado.
     *
     * @param nickname nombre de usuario que se quiere buscar
     * @return true si el nickname ya esta en uso, false en caso contrario
     */
    public boolean existeNickname(String nickname) {
        for (int i = 0; i < usuario.size(); i++) {
            if (usuario.get(i).getNickname().equals(nickname)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Guarda todas las cuentas en el archivo de cuentas. Convierte la lista a un arreglo,
     * lo serializa y le pasa los bytes al GestorArchivos. Si ocurre un error, imprime
     * el mensaje en la salida de errores.
     */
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

    /**
     * Carga las cuentas desde el archivo de cuentas y reemplaza la lista actual. Si el archivo
     * no existe o esta vacio, la lista queda vacia. Si ocurre un error al leer, imprime
     * el mensaje en la salida de errores.
     */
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

    /**
     * Devuelve la lista de las cuentas que son vendedores de dulceria.
     *
     * @return lista con los vendedores registrados (vacia si no hay ninguno)
     */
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