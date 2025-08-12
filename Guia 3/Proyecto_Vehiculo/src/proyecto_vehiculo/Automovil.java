package proyecto_vehiculo;

import javax.swing.JOptionPane;

public class Automovil extends Vehiculo {
    private int cant_puertas;

    public Automovil(int cant_puertas, String denominacion, String marca, int stock, float precio) {
        super(denominacion, marca, stock, precio);
        this.cant_puertas = cant_puertas;
    }
    public Automovil(){
        super();
        this.cant_puertas = 0;
    }
    public Automovil(int cant_puertas) {
        this.cant_puertas = cant_puertas;
    }
    public int getCant_puertas() {
        return cant_puertas;
    }
    public void setCant_puertas(int cant_puertas) {
        this.cant_puertas = cant_puertas;
    }
    public void mostrar_automovil(){
        super.mostrar_vehiculo();
        JOptionPane.showMessageDialog(null,"\n CANTIDAD DE PUERTAS: " + getCant_puertas());
    }
    public void registrar_automovil(){
        super.registrar_vehiculo();
        cant_puertas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de puertas "));
    }
    public void modificar_automovil(){    
        super.modificar_vehiculo();
        cant_puertas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de puertas "));
    }
}
