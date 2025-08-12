package restaurante;

import javax.swing.JOptionPane;

public class Postre extends Alimento {
    private String procedencia;
    private String tipo_postre;
    private String extras;

    public Postre(String procedencia, String tipo_postre, String extras) {
        this.procedencia = procedencia;
        this.tipo_postre = tipo_postre;
        this.extras = extras;
    }
    public Postre(){
        super();
        this.procedencia = "";
        this.tipo_postre = "";
        this.extras = "";    
    }
    public String getProcedencia() {
        return procedencia;
    }
    public void setProcedencia(String procedencia) {
        this.procedencia = procedencia;
    }
    public String getTipo_postre() {
        return tipo_postre;
    }
    public void setTipo_postre(String tipo_postre) {
        this.tipo_postre = tipo_postre;
    }
    public String getExtras() {
        return extras;
    }
    public void setExtras(String extras) {
        this.extras = extras;
    }
    @Override
    public void mostrar(){
        int cod = contador++;
        setNro_alimento(cod);
        JOptionPane.showMessageDialog(null,"******"
        +"\n CODIGO: " + getNro_alimento()
        +"\n NOMBRE: " + getNombre()
        +"\n PRECIO: " + getPrecio()
        + "\n PROCEDENCIA: " + getProcedencia()
        + "\n TIPO DE POSTRE: " + getTipo_postre()
        + "\n EXTRAS: " + getExtras());
    }
    @Override
    public void registrar(){
        nombre = JOptionPane.showInputDialog("Ingrese nombre: ");
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio: "));
        procedencia = JOptionPane.showInputDialog("Ingrese procedencia: ");
        tipo_postre = JOptionPane.showInputDialog("Ingrese tipo de postre: ");
        extras = JOptionPane.showInputDialog("Ingrese extras: ");
    }
    public void modificar(){
        nombre = JOptionPane.showInputDialog("Ingrese nombre: ");
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio: "));
        procedencia = JOptionPane.showInputDialog("Ingrese procedencia: ");
        tipo_postre = JOptionPane.showInputDialog("Ingrese tipo de postre: ");
        extras = JOptionPane.showInputDialog("Ingrese extras: ");    
    }
}
