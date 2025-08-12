package tienda;

import javax.swing.JOptionPane;

public class Ropa extends Producto {
    private String tamaño;

    public Ropa(String tamaño, String nombre, String marca, float precio) {
        super(nombre, marca, precio);
        this.tamaño = tamaño;
    }
    public Ropa(String tamaño) {
        this.tamaño = tamaño;
    }
    public Ropa(){
        super();
        this.tamaño = "";
    }
    public String getTamaño() {
        return tamaño;
    }
    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }
    @Override
    public void registrar(){
        boolean tamValido = false;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        while(!tamValido){
            tamaño = JOptionPane.showInputDialog("Ingrese tamaño Pequeño/Mediano/Grande");
            if(tamaño.compareToIgnoreCase("Pequeño") == 0 || tamaño.compareToIgnoreCase("Mediano") == 0 || tamaño.compareToIgnoreCase("Grande") == 0){
                tamValido = true;
                JOptionPane.showMessageDialog(null,"Tamaño valido");
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese tamaño valido (Pequeño/Mediano/Grande)");
            }
        }
    };
    
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null,"*********** DETALLES DEL PRODUCTO ***********"
        +"\n NOMBRE: " + super.getNombre()
        +"\n MARCA: " + super.getMarca()
        +"\n PRECIO: " + super.getPrecio()
        +"\n TAMAÑO: " + getTamaño()
        +"\n PRECIO FINAL: " + precio_final());       
    }
    
    @Override
    public void modificar(){
        boolean tamValido = false;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        do{
        super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        }while(super.getPrecio()<=0);
        while(!tamValido){
            tamaño = JOptionPane.showInputDialog("Ingrese tamaño Pequeño/Mediano/Grande");
            if(tamaño.compareToIgnoreCase("Pequeño") == 0 || tamaño.compareToIgnoreCase("Mediano") == 0 || tamaño.compareToIgnoreCase("Grande") == 0){
                tamValido = true;
                JOptionPane.showMessageDialog(null,"Tamaño valido");
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese tamaño valido (Pequeño/Mediano/Grande)");
            }
        }
     }
    @Override
    public float precio_final(){
        float total = 0f;
        if(getTamaño().equalsIgnoreCase("Pequeño")){
            total = super.getPrecio() + super.getPrecio() * 0.5f;
        }
        else if(getTamaño().equalsIgnoreCase("Mediano")){
            total = super.getPrecio() + super.getPrecio() * 0.7f;
        }
        else if(getTamaño().equalsIgnoreCase("Grande")){
            total = super.getPrecio() + super.getPrecio() * 0.10f;
        }
        return total;
    }
}
