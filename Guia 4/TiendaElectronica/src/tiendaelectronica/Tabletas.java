package tiendaelectronica;

import javax.swing.JOptionPane;

public class Tabletas extends Dispositivo {
    private String conectividad;

    public Tabletas(String conectividad, String marca, String modelo, float precio_base, Cargador cargador) {
        super(marca, modelo, precio_base, cargador);
        this.conectividad = conectividad;
    }

    public Tabletas(String conectividad) {
        this.conectividad = conectividad;
    }
    public Tabletas(){
        this.conectividad = "";
    }
    public String getConectividad() {
        return conectividad;
    }
    public void setConectividad(String conectividad) {
        this.conectividad = conectividad;
    }
    public void registrar_conectividad(){
        boolean validarC = false;
        super.registrar_dispositivo();
        while(!validarC){
            conectividad = JOptionPane.showInputDialog("Ingrese tipo de Conectividad: (WIFI/4G)");
            if(conectividad.equalsIgnoreCase("wifi")){
                conectividad = "WI-FI";
                validarC = true;
            }else if(conectividad.equalsIgnoreCase("4g")){
                conectividad = "4G";
                validarC = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese una conectividad valida");}
        }
    }
    public void mostrar_conectividad(){
        super.mostrar_dispositivo();
        JOptionPane.showMessageDialog(null,"*** DATOS DE TABLETAS ***"
        +"\n CONECTIVIDAD: " + getConectividad()
        +"\n PRECIO FINAL: " + precio_final()+"$");
    }
    public void modificar_tablet(){
        super.modificar_dispositivo();
        boolean validarC = false;
        super.registrar_dispositivo();
        while(!validarC){
            conectividad = JOptionPane.showInputDialog("Ingrese tipo de Conectividad: (WIFI/4G)");
            if(conectividad.equalsIgnoreCase("wifi")){
                conectividad = "WI-FI";
                validarC = true;
            }else if(conectividad.equalsIgnoreCase("4g")){
                conectividad = "4G";
                validarC = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese una conectividad valida");}
        }        
    }
    public void  eliminar_tablet(){
        super.eliminar_dispositivo();
        setConectividad("");
    }
    
    public float precio_final(){
        float total = 0f;
            if(getConectividad().equalsIgnoreCase("WI-FI")){
                total += super.getPrecio_base() * 0.10f;
            }else if(getConectividad().equalsIgnoreCase("4G")){
                total += super.getPrecio_base() * 0.20f;
            }
        return total;
    }
}
