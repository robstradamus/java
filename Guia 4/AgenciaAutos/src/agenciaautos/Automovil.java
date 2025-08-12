package agenciaautos;

import javax.swing.JOptionPane;

public class Automovil extends Vehiculos{
    private int cant_puertas;

    public Automovil(int cant_puertas, String marca, String modelo, int anio_f, float precio_base, Propietario propietario) {
        super(marca, modelo, anio_f, precio_base, propietario);
        this.cant_puertas = cant_puertas;
    }

    public Automovil(int cant_puertas) {
        this.cant_puertas = cant_puertas;
    }
    public Automovil(){
        super();
        this.cant_puertas = 0;       
    }
    public int getCant_puertas() {
        return cant_puertas;
    }
    public void setCant_puertas(int cant_puertas) {
        this.cant_puertas = cant_puertas;
    }
    public void registrar_automovil(){
        boolean validar = false;
        super.registrar_vehiculo();
        while(!validar){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 3 PUERTAS    
                        2- 5 PUERTAS                                                    
                        Ingrese una opcion para elegir cantidad de puertas: """));
            switch(op){
                case 1: cant_puertas = 3; validar = true; break;
                case 2: cant_puertas = 5; validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida");
            }
        }
    }
    public void mostrar_automovil(){
        super.mostrar_vehiculo();
        JOptionPane.showMessageDialog(null,"*** DATOS DEL AUTOMOVIL ***"
        +"\n CANTIDAD DE PUERTAS: " + getCant_puertas()
        +"\n PRECIO FINAL: " + precio_final() +"$");
    }
    public void modificar_automovil(){
        boolean validar = false;
        super.registrar_vehiculo();
        while(!validar){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 3 PUERTAS    
                        2- 5 PUERTAS                                                    
                        Ingrese una opcion para elegir cantidad de puertas: """));
            switch(op){
                case 1: cant_puertas = 3; validar = true; break;
                case 2: cant_puertas = 5; validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida");
            }
        }   
    }
    public void eliminar_automovil(){
        super.eliminar_vehiculo();
        setCant_puertas(0);
    }
    
    public float precio_final(){
        float total = 0f;
        if(getCant_puertas()==3){
            total = super.getPrecio_base() - super.getPrecio_base() * 0.05f;
        }else if(getCant_puertas()== 5){
            total = super.getPrecio_base() + super.getPrecio_base() * 0.10f;
        }
        return total;
    }
    
}
