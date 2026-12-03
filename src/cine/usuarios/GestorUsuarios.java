package cine.usuario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra las cuentas de usuario del sistema (clientes, administradores y vendedores de dulceria).
 * Las cuentas se guardan en un archivo de bytes (cuentas.dat) a traves de GestorArchivos. Al
 * iniciar, si no existe, crea la cuenta del administrador inicial (nickname elAdministrador y
 * contrasena 3l4dm1n).
 *
 * @version 1.0
 */
public class GestorUsuarios {

    /** Nombre del archivo de bytes donde se guardan las cuentas. */
    private static final String ARCHIVO_CUENTAS = "cuentas.dat";
    /** Cuentas registradas en el sistema. */
    private List<Persona> usuario;
    /** Gestor que lee y escribe el archivo de bytes. */
    private GestorArchivos gestorArchivos;
    /**
     * Carga las cuentas guardadas y se asegura de que exista la cuenta del administrador inicial.
     *
     * @param gestorArchivos gestor que lee y escribe los archivos de la aplicacion
     */
    public GestorUsuarios(GestorArchivos gestorArchivos) {
        this.gestorArchivos = gestorArchivos;
        this.usuario = new ArrayList<>();
        cargarUsuario();
        if (!existeNickname("elAdministrador")) {
            usuario.add(new Administrador("Administrador", "del", "Sistema", "elAdministrador", "3l4dm1n", "administrador@cine.com", "5500000000", "matutino", "entre semana"));
            guardarUsuario();
        }
    }

    /**
     * Registra un cliente nuevo y guarda las cuentas en el archivo de bytes.
     *
     * @param cliente cliente que se registra
     * @return true si se registro; false si ya existe una cuenta con ese nickname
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
     * Registra un empleado nuevo (administrador o vendedor de dulceria) y guarda las cuentas en el archivo de bytes.
     *
     * @param empleado empleado que se registra
     * @return true si se registro; false si ya existe una cuenta con ese nickname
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
     * Busca la cuenta cuyo nickname y contrasena coinciden con los recibidos.
     *
     * @param nickname nickname que escribio el usuario
     * @param contrasena contrasena que escribio el usuario
     * @return la cuenta encontrada, o null si los datos no son correctos
     */
    public Persona autenticar(String nickname, String contrasena) {
        for (int i = 0; i < usuario.size(); i++) {
            // cuenta que se revisa en esta vuelta del ciclo
            Persona cuenta = usuario.get(i);
            if (cuenta.getNickname().equals(nickname) && cuenta.validarContrasena(contrasena)) {
                return cuenta;
            }
        }
        return null;
    }
    /**
     * Indica si ya hay una cuenta con el nickname recibido.
     *
     * @param nickname nickname que se busca
     * @return true si el nickname ya esta registrado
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
     * Guarda todas las cuentas en el archivo de bytes. Las cuentas se convierten en un arreglo de
     * Persona, el arreglo se serializa en memoria y los bytes resultantes se mandan a GestorArchivos.
     */
    public void guardarUsuario() {
        // arreglo con todas las cuentas que se van a guardar
        Persona[] cuentas = new Persona[usuario.size()];
        for (int i = 0; i < usuario.size(); i++) {
            cuentas[i] = usuario.get(i);
        }
        try {
            // flujo de bytes en memoria donde se escribe el arreglo antes de guardarlo en el archivo
            ByteArrayOutputStream bytesEnMemoria = new ByteArrayOutputStream();
            // flujo que convierte objetos en bytes
            ObjectOutputStream flujoDeObjetos = new ObjectOutputStream(bytesEnMemoria);
            flujoDeObjetos.writeObject(cuentas);
            flujoDeObjetos.close();
            gestorArchivos.guardarBytes(ARCHIVO_CUENTAS, bytesEnMemoria.toByteArray());
        } catch (IOException e) {
            System.err.println("No se pudieron guardar las cuentas: " + e.getMessage());
        }
    }

    /**
     * Carga las cuentas desde el archivo de bytes. Si el archivo no existe o esta vacio, la lista queda vacia.
     */
    public void cargarUsuario() {
        usuario = new ArrayList<>();
        // bytes leidos del archivo de cuentas (null si el archivo no existe)
        byte[] datos = gestorArchivos.leerBytes(ARCHIVO_CUENTAS);
        if (datos == null || datos.length == 0) {
            return;
        }
        try {
            // flujo que convierte bytes en objetos
            ObjectInputStream flujoDeObjetos = new ObjectInputStream(new ByteArrayInputStream(datos));
            // arreglo de cuentas reconstruido a partir de los bytes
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
     * Devuelve todas las cuentas de vendedores de dulceria.
     *
     * @return lista con los vendedores de dulceria registrados
     */
    public List<VendedorDulceria> obtenerVendedores() {
        // vendedores encontrados entre todas las cuentas
        List<VendedorDulceria> vendedores = new ArrayList<>();
        for (int i = 0; i < usuario.size(); i++) {
            if (usuario.get(i) instanceof VendedorDulceria) {
                vendedores.add((VendedorDulceria) usuario.get(i));
            }
        }
        return vendedores;
    }
}
