package clases_empleado;

import java.util.Scanner;

import clases.Persona;

public class Empleado extends Persona {
    protected String codigoEmpleado;
    protected int horasExtras;
    protected String fechaIngreso;
    protected String area;
    protected String cargo;

    public Empleado() { super(); }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }

    @Override
    public void registrarDatos(Scanner sc) {
        super.registrarDatos(sc);
        System.out.print("Codigo de empleado: "); this.codigoEmpleado = sc.nextLine().trim();
        System.out.print("Horas extras: ");
        try {
            this.horasExtras = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido, horas extras = 0"); this.horasExtras = 0;
        }
        System.out.print("Fecha de ingreso: "); this.fechaIngreso = sc.nextLine().trim();
        System.out.print("Area: "); this.area = sc.nextLine().trim();
        System.out.print("Cargo: "); this.cargo = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Codigo empleado: " + codigoEmpleado);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Fecha ingreso: " + fechaIngreso);
        System.out.println("Area: " + area);
        System.out.println("Cargo: " + cargo);
    }
}
