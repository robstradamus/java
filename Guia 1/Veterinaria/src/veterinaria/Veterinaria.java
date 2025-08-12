package veterinaria;

import java.text.ParseException;
import java.util.Date;
import javax.swing.JOptionPane;
//No finalizado

public class Veterinaria {
    public static Mascotas vMascotas[];
    public static void main(String[] args) throws ParseException {
        Veterinaria veterinaria = new Veterinaria();
        int op,n;
        n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de mascota a registrar: "));
        vMascotas = new Mascotas[n];
        for(int i=0;i<n;i++){
            vMascotas[i] = null;
        }
        for(int i = 0;i<n;i++){
            Mascotas mascota = new Mascotas();
            mascota.registrar_mascota();
            vMascotas[i] = mascota;
        }
        for(int i=0;i<n;i++){
            vMascotas[i].mostrar_mascota();
        }
        
        do{op = Integer.parseInt(JOptionPane.showInputDialog("""
                1) Registrar n mascotas 
                2) Registrar defunción de mascota 
                3) Buscar una mascota por su nombre y especie, y modificar sus datos 
                4) Buscar una mascota por su nombre y especie, y eliminar sus datos 
                5) Listar los datos del perro más longevo. 
                6) Listar la edad de todos los conejos 
                7) Listar los datos de perros fallecidos en el mes actual 
                8) Emitir listado de gatos, ordenados por su fecha de nacimiento. 
                9) Emitir listado de las distintas 
                0) Salir
                Ingrese una opcion: """));
            switch(op){
                case 1: veterinaria.regitrar_mascota(); break;
                case 2: veterinaria.registrar_defuncion(); break;
                case 3: veterinaria.modificar_mascota(); break;
                case 4: veterinaria.eliminar_mascota(); break;
                case 5: veterinaria.perro_longevo(); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valia"); break;
            }
        }while(op!=0);
        
    }
    // Registrar n mascotas
    public void regitrar_mascota() throws ParseException{
        int n;
        do{ n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de mascota a registrar"));
        }while(n<0);
        if(vMascotas == null){
            vMascotas = new Mascotas[n];
        }else{
            Mascotas [] newvMascotas = new Mascotas[vMascotas.length + n];
            for(int i=0; i<vMascotas.length;i++){
                newvMascotas[i] = vMascotas[i];
            }
            vMascotas = newvMascotas;
        }
        for(int i=0;i<vMascotas.length;i++){
            Mascotas m = new  Mascotas();
            m.registrar_mascota();
            m.mostrar_mascota();
            vMascotas[i] = m;
        }
    }
    // Registrar defuncion de la mascota
    public void registrar_defuncion() throws ParseException{
        String nomDef = JOptionPane.showInputDialog("Ingrese nombre de la Mascota fallecida: ");
        String espDef = JOptionPane.showInputDialog("Ingrese especie de la Mascota: ");
        for(int i=0;i<vMascotas.length;i++){
            if(vMascotas[i]!= null && vMascotas[i].getNombre().equalsIgnoreCase(nomDef) && vMascotas[i].getEspecie().equalsIgnoreCase(espDef)){
                vMascotas[i].registrar_defuncion();
                vMascotas[i].mostrar_mascota();
                JOptionPane.showMessageDialog(null,"Registro realizado");
                break;
            }
        }        
    }
    //Buscar una mascota por su nombre y especie, y modificar sus datos 
    public void modificar_mascota() throws ParseException{
        String nom = JOptionPane.showInputDialog("Ingrese nombre de la mascota: ");
        String esp = JOptionPane.showInputDialog("Ingrese especie de la mascota: ");
        for(int i= 0;i<vMascotas.length;i++){
            if(vMascotas[i]!= null && vMascotas[i].getNombre().equalsIgnoreCase(nom) && vMascotas[i].getEspecie().equalsIgnoreCase(esp)){
                vMascotas[i].modificar_mascota();
                JOptionPane.showMessageDialog(null,"Mascota modificada con exito ");
                vMascotas[i].mostrar_mascota();
                break;
            }
        }        
    }
    // Buscar una mascota por su nombre y especie, y eliminar sus datos 
    public void eliminar_mascota(){
        String nomE = JOptionPane.showInputDialog("Ingrese nombre de la mascota: ");
        String espE = JOptionPane.showInputDialog("Ingrese especie de la mascota: ");
        for(int i= 0;i<vMascotas.length;i++){
            if(vMascotas[i]!= null && vMascotas[i].getNombre().equalsIgnoreCase(nomE) && vMascotas[i].getEspecie().equalsIgnoreCase(espE)){
            vMascotas[i].eliminar_mascota();
            break;
            }
        }        
    }
    // Listar los datos del perro más longevo.
    public void perro_longevo(){
        Mascotas perro_l = null;
        Date fecha_l = null;
        for(int i=0; i<vMascotas.length;i++){
            if(vMascotas[i] !=null && vMascotas[i].getEspecie().equalsIgnoreCase("Perro"))
                if(perro_l == null || (vMascotas[i].getfNacimiento().before(fecha_l))){
                    fecha_l = vMascotas[i].getfNacimiento();
                    perro_l = vMascotas[i];
                }
        }
        if(perro_l!= null){perro_l.mostrar_mascota();}else{JOptionPane.showMessageDialog(null,"No se encontraron perros registrados");}
    }
}