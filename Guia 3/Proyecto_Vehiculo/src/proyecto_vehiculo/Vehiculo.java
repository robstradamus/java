package proyecto_vehiculo;

import javax.swing.JOptionPane;

public class Vehiculo{
    private static String contador = "ABC";
    private static int numero = 100;
    private String generarID(){return contador + numero++;} // Concatenar y hacer autoincrementable la denominacion
    
    private final String denominacion;
    private String marca;
    private int stock;
    private float precio;
    
    public Vehiculo(String denominacion, String marca, int stock, float precio) {
        this.denominacion = generarID();
        this.marca = marca;
        this.stock = stock;
        this.precio = precio;
    }
    public Vehiculo(){
        this.denominacion = generarID();
        this.marca = "";
        this.stock = 0;
        this.precio = 0f;        
    }

    public static String getContador() {
        return contador;
    }
    public static void setContador(String aContador) {
        contador = aContador;
    }

    public static int getNumero() {
        return numero;
    }
    public static void setNumero(int aNumero) {
        numero = aNumero;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public void registrar_vehiculo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca del vehiculo: ");
        stock = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de de Stock disponible: "));
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio del Vehiculo"));
    }
    
    public void mostrar_vehiculo(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL VEHICULO ***"
        + "\n DENOMINACION: " + getDenominacion()
        + "\n STOCK: " + getStock()        
        + "\n MARCA: " + getMarca()
        + "\n PRECIO: " + getPrecio());
    }
    public void modificar_vehiculo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca del vehiculo: ");
        stock = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de de Stock disponible: "));
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese precio del Vehiculo"));
    }
}