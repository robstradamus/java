package constructora;

import javax.swing.JOptionPane;

public class LocalComercial extends Vivienda {
    private int cant_oficina;

    public LocalComercial(int cant_oficina, int cod_vivienda, String domicilio, float sup_terreno, float sup_edificada) {
        super(cod_vivienda, domicilio, sup_terreno, sup_edificada);
        this.cant_oficina = cant_oficina;
    }
    public LocalComercial(int cant_oficina) {
        this.cant_oficina = cant_oficina;
    }
    public LocalComercial(){
        super();
        this.cant_oficina = 0;        
    }
    public int getCant_oficina() {
        return cant_oficina;
    }
    public void setCant_oficina(int cant_oficina) {
        this.cant_oficina = cant_oficina;
    }
    public void registrar_localC(){
        super.registrar_vivienda();
        do{ cant_oficina = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Oficina"));
        }while(cant_oficina<0);
    }
    public void mostrar_localC(){
        super.mostrar_vivienda();
        JOptionPane.showMessageDialog(null, "*** DATOS DEL LOCAL COMERCIAL ***"
        +"\n CANTIDAD DE OFICINAS: " + getCant_oficina());
    }
    public void modificar_localC(){
        super.modificar_vivienda();
        do{ cant_oficina = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Oficina"));
        }while(cant_oficina<0);        
    }
}
