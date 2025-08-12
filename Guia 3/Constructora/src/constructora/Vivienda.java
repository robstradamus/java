package constructora;

import javax.swing.JOptionPane;

public class Vivienda {
    private static int idCodigo = 100;
    private int cod_vivienda;
    private String domicilio;
    private float sup_terreno;
    private float sup_edificada;

    public Vivienda(int cod_vivienda, String domicilio, float sup_terreno, float sup_edificada) {
        this.cod_vivienda = idCodigo++;
        this.domicilio = domicilio;
        this.sup_terreno = sup_terreno;
        this.sup_edificada = sup_edificada;
    }
    public Vivienda(){
        this.cod_vivienda = idCodigo++;
        this.domicilio = "";
        this.sup_terreno = 0;
        this.sup_edificada = 0;    
    }
    public static int getIdCodigo() {
        return idCodigo;
    }
    public static void setIdCodigo(int aIdCodigo) {
        idCodigo = aIdCodigo;
    }
    public int getCod_vivienda() {
        return cod_vivienda;
    }
    public void setCod_vivienda(int cod_vivienda) {
        this.cod_vivienda = cod_vivienda;
    }
    public String getDomicilio() {
        return domicilio;
    }
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    public float getSup_terreno() {
        return sup_terreno;
    }
    public void setSup_terreno(float sup_terreno) {
        this.sup_terreno = sup_terreno;
    }
    public float getSup_edificada() {
        return sup_edificada;
    }
    public void setSup_edificada(float sup_edificada) {
        this.sup_edificada = sup_edificada;
    }
    public void registrar_vivienda(){
        idCodigo++;
        domicilio = JOptionPane.showInputDialog("Ingrese Domicilio");
        do{sup_terreno = Float.parseFloat(JOptionPane.showInputDialog("Ingrse Superficie del Terreno"));}while(sup_terreno<0);
        do{sup_edificada = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Superficie Edificada"));}while(sup_edificada<0);
    }
    public void mostrar_vivienda(){
        JOptionPane.showMessageDialog(null,"*** DATOS DE LA VIVIENDA ***"
        +"\n CODIGO DE VIVIENDA: " + getCod_vivienda()
        +"\n DOMICILIO: " + getDomicilio()
        +"\n SUPERFICIE DEL TERRENO: " + getSup_terreno() + "m2"
        +"\n SUPERFICIE EDIFICADA: " + getSup_edificada() + "m2");
    }
    public void modificar_vivienda(){
        domicilio = JOptionPane.showInputDialog("Ingrese Domicilio");
        do{sup_terreno = Float.parseFloat(JOptionPane.showInputDialog("Ingrse Superficie del Terreno"));}while(sup_terreno<0);
        do{sup_edificada = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Superficie Edificada"));}while(sup_edificada<0);    
    }
}
