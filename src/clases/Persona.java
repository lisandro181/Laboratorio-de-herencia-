package clases;
import java.util.Scanner;

public abstract class Persona {
    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String fechaNacimiento;
    protected String direccion;
    protected String ciudadProcedencia;

    public Persona() {}

    public Persona(String dni, String nombre, String apellido, String fechaNacimiento,
                   String direccion, String ciudadProcedencia) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.ciudadProcedencia = ciudadProcedencia;
    }

    // Getters y setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudadProcedencia() { return ciudadProcedencia; }
    public void setCiudadProcedencia(String ciudadProcedencia) { this.ciudadProcedencia = ciudadProcedencia; }

    // Registrar datos 
    public void registrarDatos(Scanner sc) {
        System.out.print("DNI: "); this.dni = sc.nextLine().trim();
        System.out.print("Nombre: "); this.nombre = sc.nextLine().trim();
        System.out.print("Apellido: "); this.apellido = sc.nextLine().trim();
        System.out.print("Fecha de nacimiento (dd/mm/yyyy): "); this.fechaNacimiento = sc.nextLine().trim();
        System.out.print("Direccion: "); this.direccion = sc.nextLine().trim();
        System.out.print("Ciudad de procedencia: "); this.ciudadProcedencia = sc.nextLine().trim();
    }

    // imprimir datos metodo
    public void imprimirDatosPersona(String datos) {
        System.out.println();
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha nacimiento: " + fechaNacimiento);
        System.out.println("Direccion: " + direccion);
        System.out.println("Ciudad: " + ciudadProcedencia);
    }

    public void registrarCitaMedica() {
    }
}
