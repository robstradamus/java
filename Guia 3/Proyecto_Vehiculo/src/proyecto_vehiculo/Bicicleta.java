package proyecto_vehiculo;

import javax.swing.JOptionPane;

public class Bicicleta extends Vehiculo {
    private int cant_cambios;

    public Bicicleta(int cant_cambios, String denominacion, String marca, int stock, float precio) {
        super(denominacion, marca, stock, precio);
        this.cant_cambios = cant_cambios;
    }

    public Bicicleta(int cant_cambios) {
        this.cant_cambios = cant_cambios;
    }
    public Bicicleta(){
        super();
        this.cant_cambios = 0;
    }
    public int getCant_cambios() {
        return cant_cambios;
    }
    public void setCant_cambios(int cant_cambios) {
        this.cant_cambios = cant_cambios;
    }
    
    public void registrar_bicicleta(){
        super.registrar_vehiculo();
        cant_cambios = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de cambios: "));
    }
    public void mostrar_bicicleta(){
        super.mostrar_vehiculo();
        JOptionPane.showMessageDialog(null,"\n CANTIDAD DE CAMBIOS: " + getCant_cambios());
    }
    public void modificar_bicicleta(){
        super.modificar_vehiculo();
        cant_cambios = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de cambios: "));
    }
}
