package tiendaelectronica;

import javax.swing.JOptionPane;

public class Laptops extends Dispositivo {
    private String tam_pantalla;
    private int memoria_ram;

    public Laptops(String tam_pantalla, int memoria_ram, String marca, String modelo, float precio_base, Cargador cargador) {
        super(marca, modelo, precio_base, cargador);
        this.tam_pantalla = tam_pantalla;
        this.memoria_ram = memoria_ram;
    }
    public Laptops(){
        super();
        this.tam_pantalla = "";
        this.memoria_ram = 0;        
    }
    public Laptops(String tam_pantalla, int memoria_ram) {
        this.tam_pantalla = tam_pantalla;
        this.memoria_ram = memoria_ram;
    }
    public String getTam_pantalla() {
        return tam_pantalla;
    }
    public void setTam_pantalla(String tam_pantalla) {
        this.tam_pantalla = tam_pantalla;
    }
    public int getMemoria_ram() {
        return memoria_ram;
    }
    public void setMemoria_ram(int memoria_ram) {
        this.memoria_ram = memoria_ram;
    }
    public void registrar_laptop(){
        boolean validarT = false;
        boolean validarR = false;
        super.registrar_dispositivo();
        while(!validarT){
            tam_pantalla = JOptionPane.showInputDialog("Ingrese tamaño de Pantalla (PEQUEÑA/MEDIANA/GRANDE)");
            if(tam_pantalla.equalsIgnoreCase("Pequeña")){
                tam_pantalla = "Pequeña";
                validarT = true;
            }else if(tam_pantalla.equalsIgnoreCase("Mediana")){
                tam_pantalla = "Mediana";
                validarT = true;
            }else if(tam_pantalla.equalsIgnoreCase("Grande")){
                tam_pantalla = "Grande";
                validarT = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese un tamaño valido");}
        }
        while(!validarR){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 4GB                                          
                        2- 8GB                                          
                        3- 16GB                                          
                        4- 32GB
                        Eliga una capacidad de memoria RAM: """));
            switch(op){
                case 1: memoria_ram = 4; validarR = true; break;
                case 2: memoria_ram = 8; validarR = true; break;
                case 3: memoria_ram = 16; validarR = true; break;
                case 4: memoria_ram = 32; validarR = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una capacidad valida: ");break;
            }
        }
    }
    public void mostrar_laptop(){
        super.mostrar_dispositivo();
        JOptionPane.showMessageDialog(null,"*** DATOS DE LAS LAPTOPS ***"
        +"\n TAMAÑO DE PANTALLA: " + getTam_pantalla()
        +"\n MEMORIA RAM: " + getMemoria_ram() +"GB"
        +"\n PRECIO FINAL: " + precio_final()+"$");
    }
    public void modificar_laptop(){
        super.modificar_dispositivo();
        boolean validarT = false;
        boolean validarR = false;
        super.registrar_dispositivo();
        while(!validarT){
            tam_pantalla = JOptionPane.showInputDialog("Ingrese tamaño de Pantalla (PEQUEÑA/MEDIANA/GRANDE)");
            if(tam_pantalla.equalsIgnoreCase("Pequeña")){
                tam_pantalla = "Pequeña";
                validarT = true;
            }else if(tam_pantalla.equalsIgnoreCase("Mediana")){
                tam_pantalla = "Mediana";
                validarT = true;
            }else if(tam_pantalla.equalsIgnoreCase("Grande")){
                tam_pantalla = "Grande";
                validarT = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese un tamaño valido");}
        }
        while(!validarR){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 4GB                                          
                        2- 8GB                                          
                        3- 16GB                                          
                        4- 32GB
                        Eliga una capacidad de memoria RAM: """));
            switch(op){
                case 1: memoria_ram = 4; validarR = true; break;
                case 2: memoria_ram = 8; validarR = true; break;
                case 3: memoria_ram = 16; validarR = true; break;
                case 4: memoria_ram = 32; validarR = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una capacidad valida: ");break;
            }
        }    
    }
    public void eliminar_laptop(){
        super.eliminar_dispositivo();
        setTam_pantalla("");
        setMemoria_ram(0);
    }
    public float precio_final(){
        float total =0f;
        if(getTam_pantalla().equalsIgnoreCase("Mediana")){
            total = super.getPrecio_base() + super.getPrecio_base() * 0.10f;
        }else if(getTam_pantalla().equalsIgnoreCase("Grande")){
            total = super.getPrecio_base() + super.getPrecio_base() * 0.20f;
        }
        switch(getMemoria_ram()){
            case 8:
                total += 2000;
                break;
            case 16:
                total += 4000;
                break;
            case 32:
                total += 6000;
                break;
            default:
                break;
        }
        return total;
    }
    
}
