package tienda;

import javax.swing.JOptionPane;

public class Electronico extends Producto {
    private String origen;
    private String garantia;
    

    public Electronico(String origen, String garantia, String nombre, String marca, float precio) {
        super(nombre, marca, precio);
        this.origen = origen;
        this.garantia = garantia;
    }

    public Electronico(String origen, String garantia) {
        this.origen = origen;
        this.garantia = garantia;
    }
    public String getOrigen() {
        return origen;
    }
    public void setOrigen(String origen) {
        this.origen = origen;
    }
    public String getGarantia() {
        return garantia;
    }
    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }
    public Electronico(){
        super();
        this.origen = "";
        this.garantia = "";
    }
    @Override
    // Registar
    public void registrar(){
        int registrar_garantia;
        boolean valido = false;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        do{
            super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        }while(super.getPrecio()<=0);
        
        registrar_garantia = JOptionPane.showConfirmDialog(null,"Garantia ");
        if(registrar_garantia == JOptionPane.YES_OPTION){
            garantia = "SI";
        }else{
            garantia = "NO";
        }
        while(!valido){
            origen = JOptionPane.showInputDialog("Ingrese Origen Nacional/Importado: ");
            if(origen.compareToIgnoreCase("Nacional") == 0 || origen.compareToIgnoreCase("Importado") == 0){
                valido = true;
                JOptionPane.showMessageDialog(null,"Origen ingresado correctamente");                
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese origen valido Nacional/Importado");
            }
        }
    }
    @Override
    public float precio_final(){
        float total = 0f;
        if(getOrigen().equalsIgnoreCase("Nacional") && getGarantia().equalsIgnoreCase("Si")){
            total = super.getPrecio() + super.getPrecio() * 0.15f;
        }
        return total;
    }
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null,"*********** DETALLES DEL PRODUCTO ***********"
        +"\n NOMBRE: " + super.getNombre()
        +"\n MARCA: " + super.getMarca()
        +"\n PRECIO: " + super.getPrecio()
        +"\n ORIGEN: " + getOrigen()
        +"\n GARANTIA" + getGarantia()
        +"\n PRECIO FINAL: " + precio_final()); 
    }
    public void modificar(){
        boolean valido = false;
        int registrar_garantia;
        super.setNombre(JOptionPane.showInputDialog("Ingrese nombre")); 
        super.setMarca(JOptionPane.showInputDialog("Ingrese marca"));
        do{
            super.setPrecio(Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio")));
        }while(super.getPrecio()<=0);
        registrar_garantia = JOptionPane.showConfirmDialog(null,"Garantia ");
        if(registrar_garantia == JOptionPane.YES_OPTION){
            garantia = "SI";
        }else{
            garantia = "NO";
        }
        while(!valido){
            origen = JOptionPane.showInputDialog("Ingrese Origen Nacional/Importado: ");
            if(origen.compareToIgnoreCase("Nacional") == 0 || origen.compareToIgnoreCase("Importado") == 0){
                valido = true;
                JOptionPane.showMessageDialog(null,"Origen ingresado correctamente");                
            }else{
                JOptionPane.showMessageDialog(null,"Ingrese origen valido Nacional/Importado");
            }
        }        
    }
    
}
