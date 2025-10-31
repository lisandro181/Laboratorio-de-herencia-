package clases_empleado;
import java.util.Scanner;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;

    public Medico() { super(); }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public void registrarDatos(Scanner sc) {
        super.registrarDatos(sc);
        System.out.print("Especialidad: "); this.especialidad = sc.nextLine().trim();
        System.out.print("Numero de consultorio: "); this.numeroConsultorio = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println(" MEDICO ");
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numeroConsultorio);
    }

    public String getNumeroConsultorio() { return numeroConsultorio; }
}
