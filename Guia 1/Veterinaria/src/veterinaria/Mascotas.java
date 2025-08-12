package veterinaria;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import java.util.Date;

public class Mascotas {
    private static int idCodigo = 1;
    private int codigo;
    private String nombre;
    private String especie;
    private String raza;
    private Date fNacimiento;
    private Date fDefuncion;
    // Constructor sin parametros
    public Mascotas(int codigo, String nombre, String especie, String raza, Date fNacimiento, Date fDefuncion) {
        this.codigo = idCodigo++;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.fNacimiento = fNacimiento;
        this.fDefuncion = fDefuncion;
    }
    // Constructor con parametros
    public Mascotas(){
        this.codigo = 0;
        this.nombre = "";
        this.especie = "";
        this.raza = "";
        this.fNacimiento = null;
        this.fDefuncion = null;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        this.raza = raza;
    }
    public Date getfNacimiento() {
        return fNacimiento;
    }
    public void setfNacimiento(Date fNacimiento) {
        this.fNacimiento = fNacimiento;
    }
    public Date getfDefuncion() {
        return fDefuncion;
    }
    public void setfDefuncion(Date fDefuncion) {
        this.fDefuncion = fDefuncion;
    }
    public void registrar_mascota() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        int cod = idCodigo ++;
        int fDef;
        boolean especieValida = false;
        setCodigo(cod);
        nombre = JOptionPane.showInputDialog("Ingrese nombre de la mascota: ");
        while(!especieValida){
            especie = JOptionPane.showInputDialog("Ingrese Especie(Perro-Gato-Conejo)");
            if(especie.compareToIgnoreCase("Perro")== 0 || especie.compareToIgnoreCase("Gato") == 0 || especie.compareToIgnoreCase("Conejo")== 0){
                especieValida = true;
                JOptionPane.showMessageDialog(null,"Especie Valida");
            }else{  
                JOptionPane.showMessageDialog(null,"Especie incorrecta. Solo se permite Perro-Gato-Conejo");
            }
        }
        raza = JOptionPane.showInputDialog("Ingrese Raza: ");
        fNacimiento = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Nacimiento: "));
        //
        fDef = JOptionPane.showConfirmDialog(null,"¿Desea registrar Fecha de Defuncion?");
        if(fDef == JOptionPane.YES_OPTION){
            fDefuncion = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Defuncion"));
        }else{fDefuncion = null;}        
    }
   
    public void mostrar_mascota(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String fDef;
        String fnac = formato.format(fNacimiento);
        if(fDefuncion != null){
            fDef = formato.format(fDefuncion);
        }else{fDef = "No Disponible";}
        
        JOptionPane.showMessageDialog(null,"DATOS DE LA MASCOTA"
                                    +"\n CODIGO: " + getCodigo()
                                    +"\n NOMBRE: " + getNombre()
                                    +"\n ESPECIE: " + getEspecie()
                                    +"\n RAZA: " + getRaza()
                                    +"\n FECHA DE NACIMIENTO: " + fnac
                                    +"\n FECHA DE DEFUNCION: " + fDef);
    }
    public void registrar_defuncion() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        fDefuncion = formato.parse(JOptionPane.showInputDialog("Ingrese fecha de Defuncion: "));
    }
    public void modificar_mascota() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        int fDef;
        boolean especieValida = false;
        nombre = JOptionPane.showInputDialog("Ingrese nombre de la mascota: ");
        while(!especieValida){
            especie = JOptionPane.showInputDialog("Ingrese Especie(Perro-Gato-Conejo)");
            if(especie.compareToIgnoreCase("Perro")== 0 || especie.compareToIgnoreCase("Gato") == 0 || especie.compareToIgnoreCase("Conejo")== 0){
                especieValida = true;
                JOptionPane.showMessageDialog(null,"Especie Valida");
        }else{  
                JOptionPane.showMessageDialog(null,"Especie incorrecta. Solo se permite Perro-Gato-Conejo");
            }
        }
        raza = JOptionPane.showInputDialog("Ingrese Raza: ");
        fNacimiento = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Nacimiento: "));
        //
        fDef = JOptionPane.showConfirmDialog(null,"¿Desea registrar Fecha de Defuncion?");
        if(fDef == JOptionPane.YES_OPTION){
            fDefuncion = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Defuncion"));
        }else{fDefuncion = null;}        
    }
    public void eliminar_mascota(){
        setCodigo(0);
        setNombre("");
        setEspecie("");
        setRaza("");
        setfNacimiento(null);
        setfDefuncion(null);
        JOptionPane.showMessageDialog(null,"Mascota eliminada correctamente");
    }
}
