package tiendaelectronica;

import javax.swing.JOptionPane;

public abstract class Dispositivo {
    private String marca;
    private String modelo;
    private float precio_base;
    private Cargador cargador;

    public Dispositivo(String marca, String modelo, float precio_base, Cargador cargador) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio_base = precio_base;
        this.cargador = cargador;
    }
    public Dispositivo(){
        this.marca = "";
        this.modelo = "";
        this.precio_base = 0f;
        this.cargador = new Cargador();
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

    public float getPrecio_base() {
        return precio_base;
    }

    public void setPrecio_base(float precio_base) {
        this.precio_base = precio_base;
    }
    public Cargador getCargador() {
        return cargador;
    }
    public void setCargador(Cargador cargador) {
        this.cargador = cargador;
    }
    
    public void registrar_dispositivo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca: ");
        modelo = JOptionPane.showInputDialog("Ingrese Modelo: ");
        cargador.registrar_tipo();
        do{
            precio_base = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Precio Base: "));
        }while(precio_base<=0);
    }
    // continuar con mostrar y precio final, la parte de registrar esta chek¿?
    public void mostrar_dispositivo(){
        JOptionPane.showMessageDialog(null,"**** DISPOSITIVO ****"
        +"\n MARCA: " + getMarca()
        +"\n MODELO: " + getModelo()
        +"\n PRECIO BASE: " + getPrecio_base() +"$"
        +"\n TIPO CARGADOR: " + cargador.getTipo()
        +"\n POTENCIA: " + cargador.getPotencia()+"W");
    }
    public void modificar_dispositivo(){
        marca = JOptionPane.showInputDialog("Ingrese Marca: ");
        modelo = JOptionPane.showInputDialog("Ingrese Modelo: ");
        cargador.registrar_tipo();
        do{
            precio_base = Float.parseFloat(JOptionPane.showInputDialog("Ingrese Precio Base: "));
        }while(precio_base<=0);        
    }
    public void eliminar_dispositivo(){
        setMarca("");
        setModelo("");
        setPrecio_base(0);
        cargador.setPotencia(0);
        cargador.setTipo("");
    }
    public abstract float precio_final();
}
