package libreria;

import javax.swing.JOptionPane;

public class Detalle {
    private String nombre;
    private float precio_unitario;
    private int cantidad;

    public Detalle(String nombre, float precio_unitario, int cantidad) {
        this.nombre = nombre;
        this.precio_unitario = precio_unitario;
        this.cantidad = cantidad;
    }
    public Detalle(){
        this.nombre ="";
        this.precio_unitario =0f;
        this.cantidad = 0;    
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public float getPrecio_unitario() {
        return precio_unitario;
    }
    public void setPrecio_unitario(float precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public void registrar_detalleV(){
        nombre = JOptionPane.showInputDialog("Ingrese nombre de la Venta: ");
        do{precio_unitario = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Precio Unitario"));
        }while(precio_unitario<0);
        do{cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad"));
        }while(cantidad<0);
    }
    public void mostrar_detalleV(){
        JOptionPane.showMessageDialog(null,"*** DETALLES DE LA VENTA ***"
        +"\n NOMBRE: " + getNombre()
        +"\n PRECIO UNITARIO: " + getPrecio_unitario()
        +"\n CANTIDAD: " + getCantidad());
    }
}
