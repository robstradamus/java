package gestionveterinaria;

import javax.swing.JOptionPane;

public class Clientes {
    private String nom_ape;
    private String direccion;
    private Long telefono;
    private String ciudad;

    public Clientes(String nom_ape, String direccion, Long telefono, String ciudad) {
        this.nom_ape = nom_ape;
        this.direccion = direccion;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }
    public Clientes(){
        this.nom_ape = "";
        this.direccion = "";
        this.telefono = 0L;
        this.ciudad = "";
    }

    public String getNom_ape() {
        return nom_ape;
    }
    public void setNom_ape(String nom_ape) {
        this.nom_ape = nom_ape;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public Long getTelefono() {
        return telefono;
    }
    public void setTelefono(Long telefono) {
        this.telefono = telefono;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    // Registro de Clientes
    public void registrarCliente(){
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido: ");
        direccion = JOptionPane.showInputDialog("Ingrese Direccion: ");
        do{
            telefono = Long.valueOf(JOptionPane.showInputDialog("Ingrese Nº de telefono: "));
        }while(telefono <= 0);
        ciudad = JOptionPane.showInputDialog("Ingrese Ciudad: ");
    }
    // Mostrar Clientes
    public void mostrarClientes(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL CLIENTE ***"
        +"\n Nombre y Apellido: " + getNom_ape()
        +"\n Direccion: " + getDireccion()
        +"\n Nº de Telefono: " + getTelefono()
        +"\n Ciudad: " + getCiudad());
    }
}
