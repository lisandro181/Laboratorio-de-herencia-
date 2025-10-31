package clases_empleado;
import java.util.Scanner;

public class EmpleadoPlanilla extends Empleado {
    protected double salarioMensual;
    protected double porcentajeHoraExtra; // porcentaje extra

    public EmpleadoPlanilla() { super(); }

    public double getSalarioMensual() { return salarioMensual; }
    public void setSalarioMensual(double salarioMensual) { this.salarioMensual = salarioMensual; }

    @Override
    public void registrarDatos(Scanner sc) {
        super.registrarDatos(sc);
        System.out.print("Salario mensual: ");
        try {
            this.salarioMensual = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido, salario = 0"); this.salarioMensual = 0;
        }
        System.out.print("% adicional por hora extra: ");
        try {
            this.porcentajeHoraExtra = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido, porcentaje = 0"); this.porcentajeHoraExtra = 0;
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("% por hora extra: " + porcentajeHoraExtra);
    }
}
