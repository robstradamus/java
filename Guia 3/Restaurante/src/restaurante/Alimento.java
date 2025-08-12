package restaurante;

import javax.swing.JOptionPane;

public abstract class Alimento {
    public static int contador = 0;
    private int nro_alimento;
    public String nombre;
    public float precio;

    public Alimento(int nro_alimento, String nombre, float precio) {
        this.nro_alimento = contador++;
        this.nombre = nombre;
        this.precio = precio;
    }
    public Alimento(){
        this.nro_alimento = contador++;
        this.nombre = "";
        this.precio = 0f;
    }
    public static int getContador() {
        return contador;
    }
    public static void setContador(int aContador) {
        contador = aContador;
    }
    public int getNro_alimento() {
        return nro_alimento;
    }
    public void setNro_alimento(int nro_alimento) {
        this.nro_alimento = nro_alimento;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public abstract void mostrar();
    public abstract void registrar();
    public abstract void modificar();
    
    public void modificar_precio(){
        precio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese nuevo precio: "));
    }
}
