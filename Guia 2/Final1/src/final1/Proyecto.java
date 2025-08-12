package final1;

import java.text.ParseException;
import javax.swing.JOptionPane;

public  class Proyecto {
    private String nombre;
    private int duracion;
    private Miembros miembro;

    public Proyecto(String nombre, int duracion, Miembros miembro) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.miembro = miembro;
    }
    public Proyecto(){
        this.nombre = "";
        this.duracion = 0;
        this.miembro = new Miembros();        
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
    public Miembros getMiembro() {
        return miembro;
    }
    public void setMiembro(Miembros miembro) {
        this.miembro = miembro;
    }
    //public abstract void mostrar();
    public void registrar_proyecto() throws ParseException{
        boolean validarC = false;
        nombre = JOptionPane.showInputDialog("Ingrese Nombre del Proyecto");
        do{
            duracion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Duracion de Proyecto en Dias"));
        }while(duracion<0);
            int cant = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de miembros a registrar"));
            if(cant<=5){
                Miembros[] miembros = new Miembros[cant];
                for(int i=0;i<miembros.length;i++){
                    Miembros m = new Miembros();
                    m.registrar_miembro();
                    m.mostrar_miembros();
                    miembros[i] = m;
            }
        }
    }
    public void mostrar_proyecto(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL PROYECTO ***"
        +"\n NOMBRE: " + getNombre()
        +"\n DURACION: " + getDuracion() + "DIAS"
        );
    }
    
}
