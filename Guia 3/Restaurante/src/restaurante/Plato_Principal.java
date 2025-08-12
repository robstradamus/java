package restaurante;

import javax.swing.JOptionPane;

public class Plato_Principal extends Alimento{
    private int demora;
    private String tipo_pasta;
    private String salsa;

    public Plato_Principal(int demora, String tipo_pasta, String salsa) {
        this.demora = demora;
        this.tipo_pasta = tipo_pasta;
        this.salsa = salsa;
    }
    public Plato_Principal(){
        super();
        this.demora = 0;
        this.tipo_pasta = "";
        this.salsa = "";    
    }

    public int getDemora() {
        return demora;
    }
    public void setDemora(int demora) {
        this.demora = demora;
    }
    public String getTipo_pasta() {
        return tipo_pasta;
    }
    public void setTipo_pasta(String tipo_pasta) {
        this.tipo_pasta = tipo_pasta;
    }
    public String getSalsa() {
        return salsa;
    }
    public void setSalsa(String salsa) {
        this.salsa = salsa;
    }
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null,"******"
        +"\n CODIGO: " + getNro_alimento()
        +"\n NOMBRE: " + getNombre()
        +"\n PRECIO: " + getPrecio()
        +"\n DEMORA: " + getDemora()
        +"\n TIPO DE PASTA: " + getTipo_pasta()
        +"\n SALSA: " + getSalsa());       
    }
    @Override
    public void registrar(){
        nombre = JOptionPane.showInputDialog("Ingrese nombre: ");
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio: "));
        demora = Integer.parseInt(JOptionPane.showInputDialog("Ingrese tiempo de demora: "));
        tipo_pasta = JOptionPane.showInputDialog("Ingrese tipo de pasta: ");
        salsa = JOptionPane.showInputDialog("Ingrese salsa: ");
    }
    public void modificar(){
        nombre = JOptionPane.showInputDialog("Ingrese nombre: ");
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio: "));
        demora = Integer.parseInt(JOptionPane.showInputDialog("Ingrese tiempo de demora: "));
        tipo_pasta = JOptionPane.showInputDialog("Ingrese tipo de pasta: ");
        salsa = JOptionPane.showInputDialog("Ingrese salsa: ");    
    }
}
