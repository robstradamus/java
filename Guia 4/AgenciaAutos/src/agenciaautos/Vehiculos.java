package agenciaautos;

import javax.swing.JOptionPane;

public abstract class Vehiculos {
    private String marca;
    private String modelo;
    private int anio_f;
    private float precio_base;
    private Propietario propietario;

    public Vehiculos(String marca, String modelo, int anio_f, float precio_base, Propietario propietario) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio_f = anio_f;
        this.precio_base = precio_base;
        this.propietario = propietario;
    }
    public Vehiculos(){
        this.marca = "";
        this.modelo = "";
        this.anio_f = 0;
        this.precio_base = 0;
        this.propietario = new Propietario();        
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAnio_f() {
        return anio_f;
    }
    public void setAnio_f(int anio_f) {
        this.anio_f = anio_f;
    }
    public float getPrecio_base() {
        return precio_base;
    }
    public void setPrecio_base(float precio_base) {
        this.precio_base = precio_base;
    }
    public Propietario getPropietario() {
        return propietario;
    }
    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }
    public abstract float precio_final();
    public void registrar_vehiculo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca del Vehiculo");
        modelo = JOptionPane.showInputDialog("Ingrese Modelo del Vehiculo");
        do{anio_f = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Año de Fabricacion del Vehiculo"));
        }while(anio_f<=0);
        do{precio_base = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Precio del Vehiculo"));
        }while(precio_base<=0);
        JOptionPane.showMessageDialog(null, "Registre Propietario");
        propietario.registrar_propietario();
    }
    public void mostrar_vehiculo(){
        JOptionPane.showMessageDialog(null,"***DATOS DEL VEHICULO ***"
        +"\n MARCA: " + getMarca()
        +"\n MODELO: " +getModelo()
        +"\n AÑO DE FABRICACION: " + getAnio_f()
        +"\n PRECIO BASE: " + getPrecio_base()
        +"\n NOMBRE Y APELLIDO: " + propietario.getNom_ape()
        +"\n DNI: " + propietario.getDni());
    }
    public void modificar_vehiculo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca del Vehiculo");
        modelo = JOptionPane.showInputDialog("Ingrese Modelo del Vehiculo");
        do{anio_f = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Año de Fabricacion del Vehiculo"));
        }while(anio_f<=0);
        do{precio_base = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Precio del Vehiculo"));
        }while(precio_base<=0);
        JOptionPane.showMessageDialog(null, "Registre Propietario");
        propietario.registrar_propietario();        
    }
    public void eliminar_vehiculo(){
        setMarca("");
        setModelo("");
        setAnio_f(0);
        setPrecio_base(0);
        propietario.setNom_ape("");
        propietario.setDni(0);
    }
}
