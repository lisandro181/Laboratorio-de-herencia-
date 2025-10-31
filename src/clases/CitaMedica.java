package clases;
import clases_empleado.Medico;

public class CitaMedica {
    private String codigo;
    private Paciente paciente;
    private Medico medico;
    private String servicio;
    private String fecha;
    private String hora;
    private String consultorio;

    public CitaMedica(String codigo, Paciente paciente, Medico medico, String servicio, String fecha, String hora, String consultorio) {
        this.codigo = codigo;
        this.paciente = paciente;
        this.medico = medico;
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
        this.consultorio = consultorio;
    }

    public String getCodigo() { return codigo; }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }

    public void imprimirCita() {
        System.out.println();
        System.out.println("CITA: " + codigo);
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido() + " (DNI: " + paciente.getDni() + ")");
        System.out.println("Medico: " + medico.getNombre() + " " + medico.getApellido() + " (Especialidad: " + medico.getEspecialidad() + ")");
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha + "  Hora: " + hora);
        System.out.println("Consultorio: " + consultorio);
    }
}
