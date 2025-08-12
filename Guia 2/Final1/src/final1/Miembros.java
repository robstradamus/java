
package final1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Miembros{
    private static int codID =0;
    private int id;
    private String nom_ape;
    private String rol;
    private Date fecha_inc;
    private Date fecha_baja;

    public Miembros(int id, String nom_ape, String rol, Date fecha_inc, Date fecha_baja) {
        this.id = codID++;
        this.nom_ape = nom_ape;
        this.rol = rol;
        this.fecha_inc = fecha_inc;
        this.fecha_baja = fecha_baja;
    }
    public Miembros(){
        this.id = codID++;
        this.nom_ape = "";
        this.rol = "";
        this.fecha_inc = null;
        this.fecha_baja = null;    
    }
    public static int getCodID() {
        return codID;
    }
    public static void setCodID(int aCodID) {
        codID = aCodID;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom_ape() {
        return nom_ape;
    }
    public void setNom_ape(String nom_ape) {
        this.nom_ape = nom_ape;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }
    public Date getFecha_inc() {
        return fecha_inc;
    }
    public void setFecha_inc(Date fecha_inc) {
        this.fecha_inc = fecha_inc;
    }
    public Date getFecha_baja() {
        return fecha_baja;
    }

    public void setFecha_baja(Date fecha_baja) {
        this.fecha_baja = fecha_baja;
    }
    public void registrar_miembro() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        boolean validaR = false;
        id++;
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido");
        rol = JOptionPane.showInputDialog("Ingrese un Rol (Lider - Analista - Desarrollador - Tester)");
        while(validaR){
            if(rol.equalsIgnoreCase("Lider") || rol.equalsIgnoreCase("Analista") || rol.equalsIgnoreCase("Desarrollador") || rol.equalsIgnoreCase("Tester")){
                validaR = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese un Rol valido");}
        }
        fecha_inc = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Incorporacion"));
        int fech_baja = JOptionPane.showConfirmDialog(null,"¿Desea registrar Fecha de Baja?");
        if(fech_baja == JOptionPane.YES_OPTION){
            fecha_baja = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Baja"));
        }else{fecha_baja = null;}
        
    }
    public void mostrar_miembros(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String fech_inc = formato.format(fecha_inc);
        String fech_baja = formato.format(fecha_baja);

        JOptionPane.showMessageDialog(null,"*** DATOS DEL MIEMBRO ***"
        +"\n ID: " + getId()        
        +"\n NOMBRE Y APELLIDO: " + getNom_ape()
        +"\n ROL: " + getRol()
        +"\n FECHA INCORPORACION: " + fech_inc);
    }
        //+"\n FECHA DE BAJA: " + fech_baja);

}