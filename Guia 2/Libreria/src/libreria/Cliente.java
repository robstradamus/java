package libreria;

import javax.swing.JOptionPane;

public class Cliente {
    private String nom_ape;
    private String ciudad;

    public Cliente(String nom_ape, String ciudad) {
        this.nom_ape = nom_ape;
        this.ciudad = ciudad;
    }
    public Cliente(){
        this.nom_ape = "";
        this.ciudad = "";        
    }
    public String getNom_ape() {
        return nom_ape;
    }
    public void setNom_ape(String nom_ape) {
        this.nom_ape = nom_ape;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public void registrar_cliente(){
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido del Cliente");
        ciudad = JOptionPane.showInputDialog("Ingrese Ciudad");
    }
    public void mostrar_cliente(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL CLIENTE ***"
            +"\n NOMBRE Y APELLIDO: " + getNom_ape()
            +"\n CIUDAD: " + getCiudad());
    }
}
