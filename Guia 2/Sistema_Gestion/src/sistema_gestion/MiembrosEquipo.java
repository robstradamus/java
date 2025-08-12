package sistema_gestion;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class MiembrosEquipo {
    private static int contID = 0;
    private int id;
    private String nom_ape;
    private String rol;
    private Date fech_inc;
    private Date fech_baja;

    public MiembrosEquipo(int id, String nom_ape, String rol, Date fech_inc, Date fech_baja) {
        this.id = contID++;
        this.nom_ape = nom_ape;
        this.rol = rol;
        this.fech_inc = fech_inc;
        this.fech_baja = fech_baja;
    }
    public MiembrosEquipo(){
        this.id = contID++;
        this.nom_ape = "";
        this.rol = "";
        this.fech_inc = null;
        this.fech_baja = null;        
    }
    public static int getContID() {
        return contID;
    }
    public static void setContID(int aContID) {
        contID = aContID;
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
    public Date getFech_inc() {
        return fech_inc;
    }
    public void setFech_inc(Date fech_inc) {
        this.fech_inc = fech_inc;
    }
    public Date getFech_baja() {
        return fech_baja;
    }
    public void setFech_baja(Date fech_baja) {
        this.fech_baja = fech_baja;
    }
    public void registrar_miembro() throws ParseException{
        id++;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        boolean validaR = false;
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido");
        while(!validaR){
            rol = JOptionPane.showInputDialog("Ingrese Rol (Lider - Analista - Desarrollador - Tester)");
            if(rol.equalsIgnoreCase("Lider") || rol.equalsIgnoreCase("Analista") || rol.equalsIgnoreCase("Desarrollador") || rol.equalsIgnoreCase("Tester")){
                validaR = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese un rol valido");}
        }
        fech_inc = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Incorporacion"));
        int fecha_baja = JOptionPane.showConfirmDialog(null,"¿Desea registrar Fecha de Baja?");
        if(fecha_baja == JOptionPane.YES_OPTION){
            fech_baja = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Baja"));
        }else{fech_baja = null;}
    }
    public void mostrar_miembro(){
        String fecha_baja;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String fecha_inc = formato.format(fech_inc);
        if(fech_baja == null){
            fecha_baja = "Sin Asignar";
        }else{fecha_baja = formato.format(fech_baja);}
        
        JOptionPane.showMessageDialog(null,"*** DATOS DEL MIEMBRO ***"
        +"\n ID: " + getId()        
        +"\n NOMBRE Y APELLIDO: " + getNom_ape()
        +"\n ROL: " + getRol()
        +"\n FECHA INCORPORACION: " + fecha_inc
        +"\n FECHA DE BAJA: " + fecha_baja);
    }
    public void modificar_miembro() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        boolean validaR = false;
        nom_ape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido");
        while(!validaR){
            rol = JOptionPane.showInputDialog("Ingrese Rol (Lider - Analista - Desarrollador - Tester)");
            if(rol.equalsIgnoreCase("Lider") || rol.equalsIgnoreCase("Analista") || rol.equalsIgnoreCase("Desarrollador") || rol.equalsIgnoreCase("Tester")){
                validaR = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese un rol valido");}
        }
        fech_inc = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Incorporacion"));
        int fecha_baja = JOptionPane.showConfirmDialog(null,"¿Desea registrar Fecha de Baja?");
        if(fecha_baja == JOptionPane.YES_OPTION){
            fech_baja = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Baja"));
        }else{fech_baja = null;}    
    }
    public void eliminar_miembro(){
        setId(0);
        setNom_ape("");
        setRol("");
        setFech_inc(null);
        setFech_baja(null);
    
    }
}