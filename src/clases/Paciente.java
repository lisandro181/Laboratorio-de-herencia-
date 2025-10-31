package clases;
import java.util.ArrayList;
import java.util.Scanner;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> alergias = new ArrayList<>();

    public Paciente() { super(); }

    public String getNumeroHistoriaClinica() { return numeroHistoriaClinica; }
    public void setNumeroHistoriaClinica(String numeroHistoriaClinica) { this.numeroHistoriaClinica = numeroHistoriaClinica; }

    @Override
    public void registrarDatos(Scanner sc) {
        super.registrarDatos(sc);
        while (true) {
            System.out.print("Numero de historia clinica: ");
            String input = sc.nextLine().trim();
            try {
                Integer.parseInt(input); // validar numero
                this.numeroHistoriaClinica = input;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero valido."); 
            }
        }
        System.out.print("Sexo: "); this.sexo = sc.nextLine().trim();
        System.out.print("Grupo sanguineo: "); this.grupoSanguineo = sc.nextLine().trim();
        System.out.print("¿Cuántas alergias tiene?: ");
        int n = 0;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) { n = 0; }
        for (int i = 0; i < n; i++) {
            System.out.print("Alergia " + (i+1) + ": ");
            alergias.add(sc.nextLine().trim());
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Historia clinica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo sanguineo: " + grupoSanguineo);
        if (!alergias.isEmpty()) {
            System.out.println("Alergias: " + String.join(", ", alergias));
        }
    }
}
