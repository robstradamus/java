package constructora;

import javax.swing.JOptionPane;

public class Casa extends Vivienda{
    private int cant_hab;
    public Casa(int cant_hab, int cod_vivienda, String domicilio, float sup_terreno, float sup_edificada) {
        super(cod_vivienda, domicilio, sup_terreno, sup_edificada);
        this.cant_hab = cant_hab;
    }
    public Casa(int cant_hab) {
        this.cant_hab = cant_hab;
    }
    public Casa(){
        super();
        this.cant_hab = 0;        
    }
    public int getCant_hab() {
        return cant_hab;
    }
    public void setCant_hab(int cant_hab) {
        this.cant_hab = cant_hab;
    }
    public void registrar_casa(){
        super.registrar_vivienda();
        do{ cant_hab = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Habitaciones "));
        }while(cant_hab<0);
    }
    public void mostrar_casa(){
        super.mostrar_vivienda();
        JOptionPane.showMessageDialog(null,"*** DATOS DE LA CASA ***"
        +"\n CANTIDAD DE HABITACIONES: " + getCant_hab());
    }
    public void modificar_casa(){
        super.modificar_vivienda();
        do{ cant_hab = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Habitaciones "));
        }while(cant_hab<0);        
    }
}
