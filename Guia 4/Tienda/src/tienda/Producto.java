package tienda;
public abstract class Producto {
    private String nombre;
    private String marca;
    private float precio;

    public Producto(String nombre, String marca, float precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
    }
    public Producto(){
        this.nombre = "";
        this.marca = "";
        this.precio = 0f;        
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public abstract void registrar();
    public abstract void mostrar();
    public abstract float precio_final();
    public abstract void modificar();
}
