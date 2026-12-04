import java.time.*;
import java.util.*;
/** Registra peliculas, funciones y empleados. */
public class MenuAdministrador {
    private GestorCartelera gestor;
    private GestorUsuarios gestorUsuarios;
    public MenuAdministrador(GestorCartelera gestor) { this(gestor, null); }
    public MenuAdministrador(GestorCartelera gestor, GestorUsuarios usuarios) {
        this.gestor=gestor; this.gestorUsuarios=usuarios;
    }
    public void mostrar(Scanner entrada) {
        int opcion=-1;
        while (opcion!=0) {
            System.out.println("\n=== MENU DE ADMINISTRADOR ===");
            System.out.println("1. Registrar pelicula\n2. Registrar funcion\n3. Mostrar peliculas\n4. Mostrar funciones\n5. Registrar empleado\n0. Cerrar sesion");
            System.out.print("Opcion: ");
            try { opcion=Integer.parseInt(entrada.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Introduce un numero."); continue; }
            switch(opcion) {
                case 1: registrarPelicula(entrada); break;
                case 2: registrarFuncion(entrada); break;
                case 3: mostrarPeliculas(); break;
                case 4: mostrarFunciones(); break;
                case 5: registrarEmpleado(entrada); break;
                case 0: System.out.println("Cerrando sesion..."); break;
                default: System.out.println("Opcion no valida");
            }
        }
    }
    public void registrarPelicula(Scanner entrada) {
        System.out.println("\nREGISTRO DE PELICULA");
        System.out.print("Titulo: "); String titulo=entrada.nextLine().trim();
        System.out.print("Generos: "); String generos=entrada.nextLine().trim();
        System.out.print("Sinopsis: "); String sinopsis=entrada.nextLine().trim();
        System.out.print("Duracion (hh:mm): "); String duracion=entrada.nextLine().trim();
        try {
            String[] partes=duracion.split(":");
            if (partes.length!=2 || !duracion.matches("\\d{1,2}:\\d{2}")) throw new NumberFormatException();
            int horas=Integer.parseInt(partes[0]), minutos=Integer.parseInt(partes[1]);
            if (horas<0 || minutos<0 || minutos>59 || horas*60+minutos<=0) throw new NumberFormatException();
            System.out.println(gestor.registrarPelicula(new Pelicula(titulo,generos,sinopsis,horas*60+minutos))
                ? "Pelicula registrada correctamente." : "No se pudo registrar la pelicula.");
        } catch (NumberFormatException e) { System.out.println("Duracion invalida. Ejemplo: 02:15"); }
    }
    public void registrarFuncion(Scanner entrada) {
        List<Pelicula> peliculas=gestor.listarPeliculas();
        if (peliculas.isEmpty()) { System.out.println("Primero registra una pelicula."); return; }
        for(int i=0;i<peliculas.size();i++) System.out.println((i+1)+". "+peliculas.get(i).getTitulo());
        System.out.print("Pelicula (numero): ");
        try {
            int numero=Integer.parseInt(entrada.nextLine().trim());
            if(numero<1||numero>peliculas.size()) { System.out.println("Pelicula invalida."); return; }
            Pelicula pelicula=peliculas.get(numero-1);
            System.out.print("Fecha (AAAA-MM-DD): "); LocalDate fecha=LocalDate.parse(entrada.nextLine().trim());
            System.out.print("Sala (A, B o VIP): "); String nombre=entrada.nextLine().trim().toUpperCase();
            if (!Arrays.asList("A","B","VIP").contains(nombre)) { System.out.println("Sala invalida"); return; }
            System.out.println("Funciones de "+nombre+" el "+fecha+":");
            for (Funcion f:gestor.listarFuncionesProgramadas())
                if (f.getFecha().equals(fecha) && f.getSala().getNombre().equalsIgnoreCase(nombre))
                    System.out.println(f.getHora()+" - "+f.getPelicula().getTitulo());
            while(true) {
                System.out.print("Escribe Alta para registrar o Cancelar para regresar: ");
                String accion=entrada.nextLine().trim();
                if (accion.equalsIgnoreCase("Cancelar")) return;
                if (!accion.equalsIgnoreCase("Alta") && !accion.equalsIgnoreCase("Registrar")) { System.out.println("Opcion no valida."); continue; }
                System.out.print("Hora de inicio (HH:MM): ");
                try {
                    LocalTime hora=LocalTime.parse(entrada.nextLine().trim());
                    Funcion funcion=new Funcion(pelicula,Sala.crearSalaCine(nombre),fecha,hora);
                    if (gestor.registrarFuncion(funcion)) {
                        System.out.println("Registrada: " + funcion.getIdentificador()); return;
                    }
                    System.out.println("Conflicto de horario o funcion duplicada. Se requieren 30 minutos de separacion.");
                } catch (java.time.DateTimeException e) { System.out.println("Hora incorrecta."); }
            }
        } catch (NumberFormatException | java.time.DateTimeException e) { System.out.println("Dato no valido: " + e.getMessage()); }
    }
    public void registrarEmpleado(Scanner entrada) {
        if(gestorUsuarios==null) { System.out.println("Registro de empleados no configurado."); return; }
        System.out.println("\n1. Administrador\n2. Vendedor de dulceria");
        System.out.print("Tipo: "); String tipo=entrada.nextLine().trim();
        if (!tipo.equals("1") && !tipo.equals("2")) { System.out.println("Tipo invalido."); return; }
        System.out.print("Nombre(s): "); String nombres=entrada.nextLine().trim();
        System.out.print("Apellido paterno: "); String paterno=entrada.nextLine().trim();
        System.out.print("Apellido materno: "); String materno=entrada.nextLine().trim();
        System.out.print("Nickname: "); String nick=entrada.nextLine().trim();
        System.out.print("Contrasena: "); String pass=entrada.nextLine();
        System.out.print("Correo: "); String correo=entrada.nextLine().trim();
        System.out.print("Celular: "); String celular=entrada.nextLine().trim();
        System.out.print("Turno (matutino, vespertino o nocturno): "); String turno=entrada.nextLine().trim().toLowerCase();
        if(nombres.isBlank()||paterno.isBlank()||materno.isBlank()||nick.isBlank()||pass.isBlank()
            || !Arrays.asList("matutino","vespertino","nocturno").contains(turno)) {
            System.out.println("Datos invalidos.");return;
        }
        Empleado empleado;
        if (tipo.equals("1")) {
            System.out.print("Jornada (fin de semana / entre semana): "); String jornada=entrada.nextLine().trim();
            empleado=new Administrador(nombres,paterno,materno,nick,pass,correo,celular,turno,jornada);
        } else {
            System.out.print("Dia de descanso: "); String descanso=entrada.nextLine().trim();
            empleado=new VendedorDulceria(nombres,paterno,materno,nick,pass,correo,celular,turno,descanso);
        }
        System.out.println(gestorUsuarios.registrarEmpleado(empleado) ? "Empleado registrado." : "Nickname ya registrado.");
    }
    public void mostrarPeliculas() {
        List<Pelicula> peliculas=gestor.listarPeliculas();
        if (peliculas.isEmpty()) System.out.println("No hay peliculas registradas.");
        for (Pelicula p:peliculas) System.out.println(p.getTitulo()+" | "+p.getGeneros()+" | "
            +String.format("%02d:%02d",p.getDuracion()/60,p.getDuracion()%60)+" | "+p.getSinopsis());
    }
    public void mostrarFunciones() {
        List<Funcion> funciones=gestor.listarFuncionesProgramadas();
        if(funciones.isEmpty()) System.out.println("No hay funciones registradas.");
        for(Funcion f:funciones) f.mostrarFuncion();
    }
}
