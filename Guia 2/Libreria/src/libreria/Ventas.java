package libreria;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Ventas {
    private Date fecha_venta;
    private String forma_pago;
    private Cliente cliente;
    private Detalle vD[];

    public Ventas(Date fecha_venta, String forma_pago, Cliente cliente, Detalle[] vD) {
        this.fecha_venta = fecha_venta;
        this.forma_pago = forma_pago;
        this.cliente = cliente;
        this.vD = vD;
    }
    public Ventas(){
        this.fecha_venta = null;
        this.forma_pago = "";
        this.cliente = new Cliente();
        this.vD = null;       
    }
    public Date getFecha_venta() {
        return fecha_venta;
    }
    public void setFecha_venta(Date fecha_venta) {
        this.fecha_venta = fecha_venta;
    }
    public String getForma_pago() {
        return forma_pago;
    }
    public void setForma_pago(String forma_pago) {
        this.forma_pago = forma_pago;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Detalle[] getvD() {
        return vD;
    }
    public void setvD(Detalle[] vD) {
        this.vD = vD;
    }
    public void registrar_venta() throws ParseException{
        boolean validar = false;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        fecha_venta = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Venta"));
        while(!validar){
            forma_pago = JOptionPane.showInputDialog("Ingrese forma de pago -- Contado/Tarjeta --");
            if(forma_pago.equalsIgnoreCase("Contado") || forma_pago.equalsIgnoreCase("Tarjeta")){
                JOptionPane.showMessageDialog(null,"Aceptado");
                validar = true;
            }else{JOptionPane.showMessageDialog(null,"Ingrese una forma de pago valida");}
        }
        int c = JOptionPane.showConfirmDialog(null, "¿Desea registrar Cliente?");
        if(c==JOptionPane.YES_OPTION){
            cliente.registrar_cliente();
        }else{}
    }
}
