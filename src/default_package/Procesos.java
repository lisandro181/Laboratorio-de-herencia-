package default_package;
import clases.*;
import clases_empleado.*;
import java.util.Scanner;
import java.util.UUID;

public class Procesos {
    private ModeloDatos modelo = new ModeloDatos();
    private Scanner sc = new Scanner(System.in);

    public Procesos() {
        menuPrincipal();
    }

    private void menuPrincipal() {
        int opcion = -1;
        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    registrarPaciente();
                    break;
                case 2:
                    registrarEmpleado();
                    break;
                case 3:
                    registrarMedico();
                    break;
                case 4:
                    registrarCita();
                    break;
                case 5:
                    modelo.imprimirPacientes();
                    pause();
                    break;
                case 6:
                    modelo.imprimirEmpleadosEventuales();
                    pause();
                    break;
                case 7:
                    modelo.imprimirEmpleadosPlanilla();
                    pause();
                    break;
                case 8:
                    modelo.imprimirMedicos();
                    pause();
                    break;
                case 9:
                    modelo.imprimirCitas();
                    pause();
                    break;
                case 10:
                    consultarPorDNI();
                    pause();
                    break;
                case 0:
                    if (confirmarSalida()) {
                        System.out.println("Saliendo. Hasta luego.");
                        opcion = 0;
                    } else {
                        opcion = -1; 
                    }
                    break;
                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
                    pause();
                    break;
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("   SISTEMA HOSPITALARIO");
        System.out.println();
        System.out.println("1. Registrar paciente");
        System.out.println("2. Registrar empleado");
        System.out.println("3. Registrar medico");
        System.out.println("4. Registrar cita medica");
        System.out.println("5. Imprimir pacientes");
        System.out.println("6. Imprimir empleados eventuales");
        System.out.println("7. Imprimir empleados por planilla y medicos");
        System.out.println("8. Imprimir medicos");
        System.out.println("9. Imprimir citas");
        System.out.println("10 Consultar persona por DNI");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private int leerOpcion() {
        while (true) {
            String line = sc.nextLine();
            if (line == null) return -1;
            line = line.trim();
            if (line.isEmpty()) {
           
                System.out.print("Ingrese una opción (0-10): ");
                continue;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Opción inválida. Intente de nuevo: ");
            }
        }
    }

    private void pause() {
        System.out.print("\nPresione Enter para continuar...");
        sc.nextLine();
    }

    private boolean confirmarSalida() {
        System.out.print("¿Quiere cerrar el sistema? (S/N): ");
        String r = sc.nextLine().trim();
        return r.equalsIgnoreCase("s") || r.equalsIgnoreCase("y");
    }

    private void registrarPaciente() {
        System.out.println(" Registrar Paciente ");
        Paciente p = new Paciente();
        p.registrarDatos(sc);
        boolean ok = modelo.registrarPaciente(p);
        if (!ok) System.out.println(" Paciente con DNI " + p.getDni() + " ya existe."); else System.out.println(" Paciente registrado.");
    }

    private void registrarEmpleado() {
        System.out.println(" Registrar Empleado ");
        System.out.print("Tipo (1=Eventual, 2=Planilla): ");
        String t = sc.nextLine().trim();
        if (t.equals("1")) {
            EmpleadoEventual ev = new EmpleadoEventual();
            ev.registrarDatos(sc);
            boolean ok = modelo.registrarEmpleadoEventual(ev);
            if (!ok) System.out.println(" Empleado eventual con DNI " + ev.getDni() + " ya existe."); else System.out.println(" Empleado eventual registrado.");
        } else if (t.equals("2")) {
            EmpleadoPlanilla ep = new EmpleadoPlanilla();
            ep.registrarDatos(sc);
            boolean ok = modelo.registrarEmpleadoPlanilla(ep);
            if (!ok) System.out.println(" Empleado por planilla con DNI " + ep.getDni() + " ya existe."); else System.out.println(" Empleado por planilla registrado.");
        } else {
            System.out.println("Tipo no valido."); 
        }
    }

    private void registrarMedico() {
        System.out.println(" Registrar Medico ");
        Medico m = new Medico();
        m.registrarDatos(sc);
        boolean ok = modelo.registrarMedico(m);
        if (!ok) System.out.println(" Medico con DNI " + m.getDni() + " ya existe."); else System.out.println(" Medico registrado.");
    }

    private void registrarCita() {
        System.out.println(" Registrar Cita Medica ");
        System.out.print("Ingrese DNI del paciente: "); String dniP = sc.nextLine().trim();
        Paciente p = modelo.buscarPacientePorDNI(dniP);
        if (p == null) { System.out.println(" Paciente no encontrado. Registre al paciente primero."); return; }
        System.out.print("Ingrese nombre del medico: "); String nombreMed = sc.nextLine().trim();
        // buscar medico por nombre 
        Medico encontrado = null;
        for (Medico m : modelo.mapaMedicos.values()) {
            String full = (m.getNombre() + " " + m.getApellido()).trim();
            if (full.equalsIgnoreCase(nombreMed) || m.getNombre().equalsIgnoreCase(nombreMed)) {
                encontrado = m; break;
            }
        }
        if (encontrado == null) { System.out.println(" Medico no encontrado por ese nombre."); return; }
        System.out.print("Servicio: "); String servicio = sc.nextLine().trim();
        System.out.print("Fecha (dd/mm/yyyy): "); String fecha = sc.nextLine().trim();
        System.out.print("Hora (HH:MM): "); String hora = sc.nextLine().trim();
        String codigo = UUID.randomUUID().toString().substring(0,8);
        CitaMedica cita = new CitaMedica(codigo, p, encontrado, servicio, fecha, hora, encontrado.getNumeroConsultorio());
        modelo.registrarCita(cita);
        System.out.println(" Cita creada (codigo: " + codigo + ")");
    }

    private void consultarPorDNI() {
        System.out.print("Ingrese DNI a consultar: "); String dni = sc.nextLine().trim();
        Paciente p = modelo.buscarPacientePorDNI(dni);
        if (p != null) { p.imprimirDatosPersona(""); return; }
        EmpleadoEventual ev = modelo.buscarEmpleadoEventualPorDNI(dni);
        if (ev != null) { ev.imprimirDatosPersona(""); return; }
        EmpleadoPlanilla ep = modelo.buscarEmpleadoPlanillaPorDNI(dni);
        if (ep != null) { ep.imprimirDatosPersona(""); return; }
        Medico m = modelo.buscarMedicoPorDNI(dni);
        if (m != null) { m.imprimirDatosPersona(""); return; }
        System.out.println("No se encontro ninguna persona con ese DNI."); 
    }
}
