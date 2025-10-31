package clases_empleado;
import java.util.Scanner;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public EmpleadoEventual() { super(); }

    public double getHonorariosPorHora() { return honorariosPorHora; }
    public void setHonorariosPorHora(double honorariosPorHora) { this.honorariosPorHora = honorariosPorHora; }

    @Override
    public void registrarDatos(Scanner sc) {
        super.registrarDatos(sc);
        System.out.print("Honorarios por hora: ");
        try {
            this.honorariosPorHora = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido, honorarios = 0"); this.honorariosPorHora = 0;
        }
        System.out.print("Fecha termino de contrato: "); this.fechaTerminoContrato = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios/hora: " + honorariosPorHora);
        System.out.println("Fecha termino contrato: " + fechaTerminoContrato);
    }
}
