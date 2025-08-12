package gestionveterinaria;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Atencion {
    private Clientes cliente;
    private Mascotas[] mascota;
    private Date fecha;

    public Atencion(Clientes cliente, Mascotas[] mascota, Date fecha) {
        this.cliente = cliente;
        this.mascota = mascota;
        this.fecha = fecha;
    }
    public Atencion(){
        this.cliente = null;
        this.mascota = null;
        this.fecha = null;
    }
    public Clientes getCliente() {
        return cliente;
    }
    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }
    public Mascotas[] getMascota() {
        return mascota;
    }
    public void setMascota(Mascotas[] mascota) {
        this.mascota = mascota;
    }
    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    // Registrar Atencion
    public void registrarAtencion() throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyy");
        int i, cant;
        if(cliente == null){
            cliente = new Clientes();
        }
        JOptionPane.showMessageDialog(null,"Ingrese los datos del cliente: ");
        cliente.registrarCliente();
        do{
        cant = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de mascota a registrar: "));
        }while(cant <= 0);
        mascota = new Mascotas[cant];
        for(i=0; i<cant;i++){
            mascota[i] = new Mascotas();
            mascota[i].registrarMascotas();
            mascota[i].mostrarMascotas();
        }
        fecha = formato.parse(JOptionPane.showInputDialog("Ingrese fecha: "));
    }
    // mostrar datos de atencion
    public void mostrarAtencion(){
        int i;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String f = formato.format(fecha);
        JOptionPane.showMessageDialog(null,"*** REGISTRO DE ATENCION ***"
        +"\n Fecha de Atencion: " + f);
        if(mascota ==null || mascota.length == 0){
            JOptionPane.showMessageDialog(null,"No hay Mascotas registradas ");
            return;
        }
        for(i=0;i<mascota.length;i++){
            if(mascota[i] != null){
                getCliente().mostrarClientes();
                getMascota()[i].mostrarMascotas();
            }
        }
    }
    // Punto 2
    public void mostrarEspecieCiudad(String especie, String ciudad){
        String nom, dir;
        boolean encontrado = false;
        int i, edad;
        if(mascota == null || mascota.length == 0){
            JOptionPane.showMessageDialog(null,"No hay mascotas registradas");
            return;
        }
        for(i=0;i<mascota.length;i++){
            if(mascota[i]!=null && mascota[i].getEspecie().equalsIgnoreCase(especie) && cliente.getCiudad().equalsIgnoreCase(ciudad)){
                nom = mascota[i].getNombre();
                //edad = mascota[i].getfNac();
                dir = cliente.getDireccion();
                encontrado = true;
                
                JOptionPane.showMessageDialog(null,
                        "Nombre de la Mascota: " + nom
                        +"\n Ciudad: " + dir);
                
            }
        }
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No se encontraron Mascotas que cumplan con el criterio ");
        }
    }
    //3. Listar los datos de los clientes que tienen perros o gatos de hasta 6 meses.
    public void cant_meses(){
        boolean encontrado = false;
        for(int i=0;i<mascota.length; i++){
            if((mascota[i].getRaza().equalsIgnoreCase("Perro")||mascota[i].getRaza().equalsIgnoreCase("Gato")) && mascota[i].calcularEdad()<=6){
                JOptionPane.showMessageDialog(null,"Clientes");
                this.getCliente();
                encontrado = true;
            }
        }
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No hay Mascotas con 6 meses de Edad");
        }
    }
}
