package clases;
import java.util.*;
import clases_empleado.*;


public class ModeloDatos {
    protected HashMap<String, Paciente> mapaPacientes = new HashMap<>();
    protected HashMap<String, EmpleadoEventual> mapaEventuales = new HashMap<>();
    protected HashMap<String, EmpleadoPlanilla> mapaPlanilla = new HashMap<>();
    public HashMap<String, Medico> mapaMedicos = new HashMap<>();
    protected ArrayList<CitaMedica> listaCitas = new ArrayList<>();

    public boolean registrarPaciente(Paciente p) {
        if (mapaPacientes.containsKey(p.getDni())) return false;
        mapaPacientes.put(p.getDni(), p);
        return true;
    }

    public boolean registrarEmpleadoEventual(EmpleadoEventual e) {
        if (mapaEventuales.containsKey(e.getDni())) return false;
        mapaEventuales.put(e.getDni(), e);
        return true;
    }

    public boolean registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        if (mapaPlanilla.containsKey(e.getDni())) return false;
        mapaPlanilla.put(e.getDni(), e);
        return true;
    }

    public boolean registrarMedico(Medico m) {
        if (mapaMedicos.containsKey(m.getDni())) return false;
        mapaMedicos.put(m.getDni(), m);
        return true;
    }

    public Paciente buscarPacientePorDNI(String dni) { return mapaPacientes.get(dni); }
    public EmpleadoEventual buscarEmpleadoEventualPorDNI(String dni) { return mapaEventuales.get(dni); }
    public EmpleadoPlanilla buscarEmpleadoPlanillaPorDNI(String dni) { return mapaPlanilla.get(dni); }
    public Medico buscarMedicoPorDNI(String dni) { return mapaMedicos.get(dni); }

    // Cita
    public void registrarCita(CitaMedica c) { listaCitas.add(c); }

    //validaciones
    public void imprimirPacientes() {
        if (mapaPacientes.isEmpty()) { System.out.println(" No hay pacientes registrados."); return; }
        for (Paciente p : mapaPacientes.values()) p.imprimirDatosPersona(""); 
    }

    public void imprimirEmpleadosEventuales() {
        if (mapaEventuales.isEmpty()) { System.out.println(" No hay empleados eventuales registrados."); return; }
        for (EmpleadoEventual e : mapaEventuales.values()) e.imprimirDatosPersona(""); 
    }

    public void imprimirEmpleadosPlanilla() {
        if (mapaPlanilla.isEmpty() && mapaMedicos.isEmpty()) { System.out.println(" No hay empleados por planilla ni medicos registrados."); return; }
        System.out.println(" EMPLEADOS POR PLANILLA ");
        for (EmpleadoPlanilla e : mapaPlanilla.values()) e.imprimirDatosPersona(""); 
        System.out.println("");
        for (Medico m : mapaMedicos.values()) m.imprimirDatosPersona(""); 
    }

    public void imprimirMedicos() {
        if (mapaMedicos.isEmpty()) { System.out.println(" No hay medicos registrados."); return; }
        for (Medico m : mapaMedicos.values()) m.imprimirDatosPersona(""); 
    }

    public void imprimirCitas() {
        if (listaCitas.isEmpty()) { System.out.println(" No hay citas registradas."); return; }
        for (CitaMedica c : listaCitas) c.imprimirCita();
    }
}
