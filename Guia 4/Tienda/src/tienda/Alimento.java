package tienda;

import javax.swing.JOptionPane;

public class Alimento extends Producto {
    private String tipo;

    public Alimento(String tipo, String nombre, String marca, float precio) {
        super(nombre, marca, precio);
        this.tipo = tipo;
    }

    public Alimento() {
        super();
        this.tipo = "";
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void registrar(){
        boolean valido = false;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        do{
            super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        }while(super.getPrecio()<=0);
        while(!valido){
            tipo = JOptionPane.showInputDialog("Ingrese tipo Perecedero/No Perecedero");
            if(tipo.compareToIgnoreCase("Perecedero") == 0 || tipo.compareToIgnoreCase("No Perecedero") == 0){
                valido = true;
                JOptionPane.showMessageDialog(null,"Ingreso Sastifactorio");
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese tipo de alimento valido Perecedero/No Perecedero");
            }
        }
    }
    public float precio_final(){
        float total = 0f;
        if(getTipo().equalsIgnoreCase("Perecedero")){
            total = super.getPrecio() + super.getPrecio() * 0.05f;
        }else if(getTipo().equalsIgnoreCase("No perecedero")){
            total = super.getPrecio() - super.getPrecio() * 0.10f; 
        }
        return total;
    }
    public void mostrar(){
        JOptionPane.showMessageDialog(null,"*********** DETALLES DEL PRODUCTO ***********"
        +"\n NOMBRE: " + super.getNombre()
        +"\n MARCA: " + super.getMarca()
        +"\n PRECIO: " + super.getPrecio()
        +"\n TIPO: " + getTipo()
        +"\n PRECIO FINAL: " + precio_final());
    }
    @Override
    public void modificar(){
        boolean valido = false;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        do{
            super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        }while(super.getPrecio()<=0);
        while(!valido){
            tipo = JOptionPane.showInputDialog("Ingrese tipo Perecedero/No Perecedero");
            if(tipo.compareToIgnoreCase("Perecedero") == 0 || tipo.compareToIgnoreCase("No Perecedero") == 0){
                valido = true;
                JOptionPane.showMessageDialog(null,"Ingreso Sastifactorio");
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese tipo de alimento valido Perecedero/No Perecedero");
            }
        }   
    }
}