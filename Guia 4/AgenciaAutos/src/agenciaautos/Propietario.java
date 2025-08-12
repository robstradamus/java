package agenciaautos;

import javax.swing.JOptionPane;

public class Propietario {
    private String nom_ape;
    private long dni;

    public Propietario(String nom_ape, long dni) {
        this.nom_ape = nom_ape;
        this.dni = dni;
    }
    public Propietario(){
        this.nom_ape = "";
        this.dni = 0l;        
    }
    public String getNom_ape() {
        return nom_ape;
    }
    public void setNom_ape(String nom_ape) {
        this.nom_ape = nom_ape;
    }
    public long getDni() {
        return dni;
    }
    public void setDni(long dni) {
        this.dni = dni;
    }
    public void registrar_propietario(){
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido: ");
        dni = Long.parseLong(JOptionPane.showInputDialog("Ingrese Nº DNI: "));
    }
}
