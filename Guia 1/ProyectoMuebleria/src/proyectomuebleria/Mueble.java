package proyectomuebleria;

import javax.swing.JOptionPane;

public class Mueble {
    private static int idCodigo = 100;
    private int codigo;
    private String descripcion;
    private int stock;
    private String color;
    private String origen;
    private Float precio;
    private String oferta;

    public Mueble(int codigo, String descripcion, int stock, String color, String origen, Float precio, String oferta) {
        this.codigo = idCodigo++;
        this.descripcion = descripcion;
        this.stock = stock;
        this.color = color;
        this.origen = origen;
        this.precio = precio;
        this.oferta = oferta;
    }
    public Mueble(){
        this.codigo =0;
        this.descripcion = "";
        this.stock = 0;
        this.color = "";
        this.origen = "";
        this.precio = 0f;
        this.oferta = "";        
    }

    public static int getIdCodigo() {
        return idCodigo;
    }
    public static void setIdCodigo(int aIdCodigo) {
        idCodigo = aIdCodigo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public String getOrigen() {
        return origen;
    }
    public void setOrigen(String origen) {
        this.origen = origen;
    }
    public Float getPrecio() {
        return precio;
    }
    public void setPrecio(Float precio) {
        this.precio = precio;
    }
    public String getOferta() {
        return oferta;
    }
    public void setOferta(String oferta) {
        this.oferta = oferta;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    public void registrar_mueble(){
        this.codigo = idCodigo++;
        boolean validar = false;
        int reg_oferta;
        descripcion = JOptionPane.showInputDialog("Ingrese Descripcion del mueble: ");
        stock = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Stock: "));
        while(!validar){
            origen  = JOptionPane.showInputDialog("Ingrese Origen (Nacional/Importado)");
            if(origen.equalsIgnoreCase("nacional")||origen.equalsIgnoreCase("importado")){
                validar = true;
            }else{JOptionPane.showMessageDialog(null,"Origen Incorreto. Ingrese Nacional o Importado");}
        }
        color = JOptionPane.showInputDialog("Ingrese Color del Mueble: ");
        do{precio = Float.valueOf(JOptionPane.showInputDialog("Ingrese precio del mueble: "));
        }while(precio<0);
        reg_oferta = JOptionPane.showConfirmDialog(null,"¿Desea registrar oferta?");
        if(reg_oferta == JOptionPane.YES_OPTION){
            oferta = "SI";
        }else{
            oferta = "NO";
        }
    }
    public void mostrar_mueble(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL MUEBLE ***"
        +"\n CODIGO: " + getCodigo()        
        +"\n DESCRIPCION: " + getDescripcion()
        +"\n STOCK: " + getStock()
        +"\n ORIGEN: "+ getOrigen()
        +"\n COLOR: " + getColor()        
        +"\n PRECIO: " + getPrecio()
        +"\n OFERTA: " + getOferta());
    }
    public void modificar_mueble(){
        boolean validar = false;
        int reg_oferta;
        descripcion = JOptionPane.showInputDialog("Ingrese Descripcion del mueble: ");
        stock = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Stock: "));
        while(!validar){
            origen  = JOptionPane.showInputDialog("Ingrese Origen (Nacional/Importado)");
            if(origen.equalsIgnoreCase("nacional")||origen.equalsIgnoreCase("importado")){
                validar = true;
            }else{JOptionPane.showMessageDialog(null,"Origen Incorreto. Ingrese Nacional o Importado");}
        }
        color = JOptionPane.showInputDialog("Ingrese Color del Mueble: ");
        do{precio = Float.valueOf(JOptionPane.showInputDialog("Ingrese precio del mueble: "));
        }while(precio<0);
        reg_oferta = JOptionPane.showConfirmDialog(null,"¿Desea registrar oferta?");
        if(reg_oferta == JOptionPane.YES_OPTION){
            oferta = "Si";
        }else{
            oferta = "No";
        }        
    }
    public void eliminar_mueble(){
        setCodigo(0);
        setDescripcion("");
        setStock(0);
        setOrigen("");
        setPrecio(0f);
        setOferta("");
    }
}
