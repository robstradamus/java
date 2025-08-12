package sistema_gestion;

import java.text.ParseException;
import javax.swing.JOptionPane;

public class Proyectos {
    private String nombre;
    private int duracion;
    private MiembrosEquipo[] Miembro;

    public Proyectos(String nombre, int duracion, MiembrosEquipo Miembro) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.Miembro = new MiembrosEquipo[10];
    }
    public Proyectos(){
        this.nombre = "";
        this.duracion =0;
        this.Miembro = new MiembrosEquipo[10];        
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public MiembrosEquipo[] getMiembro() {
        return Miembro;
    }
    public MiembrosEquipo[] setMiembro(){
        return Miembro;
    }
    public void registrar_proyecto() throws ParseException{
        boolean cantValida = false;
        Miembro = new MiembrosEquipo[10];
        int miembrosActuales = 0;
        int cant_miembros = 0;
        
        nombre = JOptionPane.showInputDialog("Ingrese Nombre del Proyecto");
        do{duracion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Duracion en Dias del Proyecto"));}while(duracion <0);
        
        while(!cantValida){
            cant_miembros = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de miembros a registrar"));
            if(cant_miembros >0 && cant_miembros <= Miembro.length){ cantValida = true;}
            else{JOptionPane.showMessageDialog(null,"La cantidad de Miembros a registrar no puede exceder el Limite -10-");}
        }
        
        for(int i=0;i<cant_miembros;i++){
            MiembrosEquipo m = new MiembrosEquipo();
            m.registrar_miembro();
            Miembro[miembrosActuales] = m;
            miembrosActuales++;
        }        
    } 
    
    public void mostrar_proyecto(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL PROYECTO ***"
        +"\n NOMBRE: " + getNombre()
        +"\n DURACION: " + getDuracion() + " DIAS");
        
        for(int i=0;i<Miembro.length;i++){
            if(Miembro[i] != null){
                Miembro[i].mostrar_miembro();
            }
        }
    }
    
}
