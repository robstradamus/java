package agenciaautos;

import javax.swing.JOptionPane;

public class Motocicletas extends Vehiculos {
    private int cilindradas;

    public Motocicletas(int cilindradas, String marca, String modelo, int anio_f, float precio_base, Propietario propietario) {
        super(marca, modelo, anio_f, precio_base, propietario);
        this.cilindradas = cilindradas;
    }

    public Motocicletas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
    public Motocicletas(){
        super();
        this.cilindradas = 0;        
    }
    public int getCilindradas() {
        return cilindradas;
    }
    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
    public void registrar_moto(){
        boolean validar = false;
        super.registrar_vehiculo();
        while(!validar){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 150cc
                        2- 300cc
                        3- 500cc
                        4- 650cc
                        Ingrese una opcion para registrar CC: """));
            switch(op){
                case 1: cilindradas = 150; validar = true; break;
                case 2: cilindradas = 300; validar = true; break;
                case 3: cilindradas = 500; validar = true; break;
                case 4: cilindradas = 650;validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
            
        }
    }
    public void mostrar_moto(){
        super.mostrar_vehiculo();
        JOptionPane.showMessageDialog(null,"*** DATOS DE LA MOTOCICLETA ***"
        +"\n CILINDRADAS: " + getCilindradas()+"CC"
        +"\n PRECIO FINAL: " + precio_final()+"$");
    }
    public void modificar_moto(){
        super.modificar_vehiculo();
        boolean validar = false;
        super.registrar_vehiculo();
        while(!validar){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 150cc
                        2- 300cc
                        3- 500cc
                        4- 650cc
                        Ingrese una opcion para registrar CC: """));
            switch(op){
                case 1: cilindradas = 150; validar = true; break;
                case 2: cilindradas = 300; validar = true; break;
                case 3: cilindradas = 500; validar = true; break;
                case 4: cilindradas = 650;validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
            
        }    
    }
    public void eliminar_moto(){
        super.eliminar_vehiculo();
        setCilindradas(0);
    }
    public float precio_final(){
        float total =0f;
        switch(getCilindradas()){
            case 150: total = super.getPrecio_base() + 0; break;
            case 300: total = super.getPrecio_base() + 5000; break;
            case 500: total = super.getPrecio_base() + 10000; break;
            case 650: total = super.getPrecio_base() + 15000; break;
            default: break;
        }
        return total;
    }
    
}
