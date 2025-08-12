package gestionveterinaria;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Mascotas {
    private String nombre;
    private String especie;
    private Date fNac;
    private String raza;

    public Mascotas(String nombre, String especie, Date fNac, String raza) {
        this.nombre = nombre;
        this.especie = especie;
        this.fNac = fNac;
        this.raza = raza;
    }
    public Mascotas(){
        this.nombre = "";
        this.especie = "";
        this.fNac= null;
        this.raza = "";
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
    public Date getfNac() {
        return fNac;
    }
    public void setfNac(Date fNac) {
        this.fNac = fNac;
    }
    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        this.raza = raza;
    }
    // falta desarrollar
    public int calcularEdad(){
        Date hoy = new Date();
        int meses = (hoy.getYear() - fNac.getYear()) *12 + (hoy.getMonth() - fNac.getMonth());
        return meses;
    }
    // Registrar Mascotas
    public void registrarMascotas() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        nombre = JOptionPane.showInputDialog("Ingrese nombre de la Mascota: ");
        especie = JOptionPane.showInputDialog("Ingrese Especie: ");
        fNac = formato.parse(JOptionPane.showInputDialog("Ingrese fecha de nacimiento"));
        raza = JOptionPane.showInputDialog("Ingrese raza: ");
    }
    // Mostrar Mascotas
    public void mostrarMascotas(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String fnac = formato.format(fNac);
        JOptionPane.showMessageDialog(null,"***DATOS DE LA MASCOTA***"
        +"\n Nombre: " + getNombre()
        +"\n Especie: " + getEspecie()
        +"\n Fecha de Nacimiento: " + fnac
        +"\n Raza: " + getRaza());
    }
}
