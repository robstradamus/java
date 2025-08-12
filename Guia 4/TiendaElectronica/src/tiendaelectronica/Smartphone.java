package tiendaelectronica;

import javax.swing.JOptionPane;

public class Smartphone extends Dispositivo{
    private int almacenamiento;
    private String cam_front;
    private String cam_tele;

    public Smartphone(int almacenamiento, String cam_front, String cam_tele, String marca, String modelo, float precio_base, Cargador cargador) {
        super(marca, modelo, precio_base, cargador);
        this.almacenamiento = almacenamiento;
        this.cam_front = cam_front;
        this.cam_tele = cam_tele;
    }

    public Smartphone(int almacenamiento, String cam_front, String cam_tele) {
        this.almacenamiento = almacenamiento;
        this.cam_front = cam_front;
        this.cam_tele = cam_tele;
    }
    public Smartphone(){
        super();
        this.almacenamiento = 0;
        this.cam_front = "";
        this.cam_tele = "";        
    }
    public int getAlmacenamiento() {
        return almacenamiento;
    }
    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }
    public String getCam_front() {
        return cam_front;
    }
    public void setCam_front(String cam_front) {
        this.cam_front = cam_front;
    }

    public String getCam_tele() {
        return cam_tele;
    }
    public void setCam_tele(String cam_tele) {
        this.cam_tele = cam_tele;
    }
    // Calcular precio final
    
    public void registrar_smartphone(){
        boolean validarA = false;
        super.registrar_dispositivo();
        while(!validarA){
            int op= Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 128 GB
                        2- 256 GB
                        3- 512 GB                                                                           
                        Ingrese una opcion para incorporar Almacenamiento: """));
            switch(op){
                case 1: almacenamiento = 128; validarA = true; break;
                case 2: almacenamiento = 256; validarA = true; break;
                case 3: almacenamiento = 512; validarA = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion de Almacenamiento valida");
                    break;
            }
        }
        int registrar_cam = JOptionPane.showConfirmDialog(null, "¿Posee Camara Frontal?");
        if(registrar_cam == JOptionPane.YES_OPTION){
            cam_front = "Si";
        }else{
            cam_front = "No";
        }
        int registrar_cam1 = JOptionPane.showConfirmDialog(null,"¿Posee Camara Teleobjetivo?");
        if(registrar_cam1 == JOptionPane.YES_OPTION){
            cam_tele = "Si";
        }else{
            cam_tele = "No";
        }
    }
    // mostrar smartphone
    public void mostrar_smartphone(){
        super.mostrar_dispositivo();
        JOptionPane.showMessageDialog(null,"*** DATOS DEL SMARTPHONE ***"
        +"\n ALMACENAMIENTO: " + getAlmacenamiento() +"GB"
        +"\n CAMARA FRONTAL: " + getCam_front()
        +"\n CAMARA TELEOBJETIVO: " + getCam_tele()
        +"\n PRECIO FINAL: " + precio_final() +"$");
        
    }
    public void modificar_smartphone(){
        super.modificar_dispositivo();
        boolean validarA = false;
        while(!validarA){
            int op= Integer.parseInt(JOptionPane.showInputDialog("""
                        1- 128 GB
                        2- 256 GB
                        3- 512 GB                                                                           
                        Ingrese una opcion para incorporar Almacenamiento: """));
            switch(op){
                case 1: almacenamiento = 128; validarA = true; break;
                case 2: almacenamiento = 256; validarA = true; break;
                case 3: almacenamiento = 512; validarA = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion de Almacenamiento valida");
                    break;
            }
        }
        int registrar_cam = JOptionPane.showConfirmDialog(null, "¿Posee Camara Frontal?");
        if(registrar_cam == JOptionPane.YES_OPTION){
            cam_front = "Si";
        }else{
            cam_front = "No";
        }
        int registrar_cam1 = JOptionPane.showConfirmDialog(null,"¿Posee Camara Teleobjetivo?");
        if(registrar_cam1 == JOptionPane.YES_OPTION){
            cam_tele = "Si";
        }else{
            cam_tele = "No";
        }        
    }
    public void eliminar_smartphone(){
        super.eliminar_dispositivo();
        setAlmacenamiento(0);
        setCam_front("");
        setCam_tele("");
    }
    public float precio_final(){
        float total= 0f;
        if(getAlmacenamiento()== 128){
            total = super.getPrecio_base() + 2000;
        }
        else if(getAlmacenamiento() == 256){
            total = super.getPrecio_base() + 4000;
        }
        else if(getAlmacenamiento() == 512){
            total = super.getPrecio_base() + 6000;
        }
        if(getCam_front().equalsIgnoreCase("Si")){
            total += 5000;
        }
        if(getCam_tele().equalsIgnoreCase("Si")){
            total+=500;
        }
        return total;
    }
}
