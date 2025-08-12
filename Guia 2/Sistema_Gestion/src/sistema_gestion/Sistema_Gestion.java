package sistema_gestion;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
// Finalizado al 90%
public class Sistema_Gestion {
    public static Proyectos vPro[];
    public static void main(String[] args) throws ParseException {
        Sistema_Gestion s = new Sistema_Gestion();
        int op,n;
        do{
            n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese una cantidad de Proyectos a registrar"));
        }while(n<0);
        vPro = new Proyectos[n];
        for(int i=0;i<vPro.length;i++){
            Proyectos p = new Proyectos();
            p.registrar_proyecto();
            p.mostrar_proyecto();
            vPro[i] = p;
        }
        do{
             op = Integer.parseInt(JOptionPane.showInputDialog("""
                        --- MENU SISTEMA GESTION DE PROYECTOS ---                                       
                        1. Informar todos los datos del proyecto 
                        2. Ingresar un rol y listar todos los miembros de equipo con ese rol 
                        3. Determinar la cantidad de miembros de equipo con el rol de Líder 
                        4. Determinar la cantidad de miembros de equipo con el rol Analista 
                        5. Determinar la cantidad de miembros de equipo con el rol Desarrollador 
                        6. Determinar la cantidad de miembros de equipo con el rol Tester 
                        7. Listar los datos  del miembro de equipo incorporado recientemente  
                        8. Buscar un miembro de equipo por su nombre (ID) y asignarle una fecha de baja 
                        9. Buscar un miembro de equipo por su nombre (ID) y modificarlo 
                        10. Listar el nombre y apellido de desarrolladores que estén asignados a proyectos que tengan una duración superior a 6 meses.    
                        0. Salir                                      
                        Ingrese una opcion: """));
            switch(op){
                case 1: s.datos_proyectos(); break;
                case 2: String rol = JOptionPane.showInputDialog("Ingrese un Rol a buscar");
                        s.busqueda_rol(rol); break;
                case 3: s.cant_roles("Lider"); break;       
                case 4: s.cant_roles("Analista"); break;       
                case 5: s.cant_roles("Desarrollador"); break;       
                case 6: s.cant_roles("Tester"); break; 
                case 7: JOptionPane.showMessageDialog(null,"En Mantenimiento"); break;
                case 8: int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID a buscar: "));
                        s.busqueda_id(id); break;
                case 10: s.listar_desarrolladores(); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
        }while(op != 0);
       
    }
    //1. Informar todos los datos del proyecto 
    public void datos_proyectos(){
        for(int i=0;i<vPro.length;i++){
            if(vPro!=null){
                JOptionPane.showMessageDialog(null,"*** DATOS DE LOS PROYECTOS ***");
                vPro[i].mostrar_proyecto();
            }
        }
    }
    //2. Ingresar un rol y listar todos los miembros de equipo con ese rol 
    public void busqueda_rol(String rol){
        boolean encontrado = false;
        for(int i=0;i<vPro.length;i++){
            if(vPro[i]!= null){
                MiembrosEquipo[] miembros = vPro[i].getMiembro();
                for(int j=0;j<miembros.length;j++){
                    if(miembros[j] != null && miembros[j].getRol().equalsIgnoreCase(rol)){
                        miembros[j].mostrar_miembro();
                        encontrado = true;
                    }
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Miembros con Rol: " + rol);}
    }
    //3. Determinar la cantidad de miembros de equipo con el rol de Líder / Analista / Desarrollador / Tester
    public void cant_roles(String rol){
        int cant = 0;
        boolean encontrado = false;
        for(int i=0;i<vPro.length;i++){
            if(vPro[i]!= null){
                MiembrosEquipo[] miembros = vPro[i].getMiembro();
                for(int j=0;j<miembros.length;j++){
                    if(miembros[j] != null && miembros[j].getRol().equalsIgnoreCase(rol)){
                        cant++;
                        encontrado = true;
                    }
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Miembros con Rol: " + rol);}
        else{JOptionPane.showMessageDialog(null,"Cantidad de Miembros con Rol: " + rol + ":"+cant);}
    }
    //8. Buscar un miembro de equipo por su nombre (ID) y asignarle una fecha de baja 
    public void busqueda_id(int id) throws ParseException{
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        boolean encontrado = false;
        for(int i=0;i<vPro.length;i++){
            if(vPro[i]!= null){
                MiembrosEquipo[] miembros = vPro[i].getMiembro();
                for(int j=0;j<miembros.length;j++){
                    if(miembros[j] != null && miembros[j].getId() == id){
                        if(miembros[j].getFech_baja() == null ){
                            Date fecha_baja = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Baja"));
                            JOptionPane.showMessageDialog(null,"Fecha de Baja establecida correctamente");
                            miembros[j].setFech_baja(fecha_baja);
                        }else{JOptionPane.showMessageDialog(null, "El Miembro ya posee una Fecha de Baja");}
                    }
                    encontrado = true;
                    break;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Miembros con ID: " + id);}       
    }
    //9. Buscar un miembro de equipo por su nombre (ID) y modificarlo 
    public void mod_miembro( int id) throws ParseException{
        boolean encontrado = false;
        for(int i=0;i<vPro.length;i++){
            if(vPro[i]!= null){
                MiembrosEquipo[] miembros = vPro[i].getMiembro();
                for(int j=0;j<miembros.length;j++){
                    if(miembros[j] != null && miembros[j].getId() == id){
                        miembros[j].modificar_miembro();
                        JOptionPane.showMessageDialog(null,"Miembro modificado exitosamente");
                        miembros[j].mostrar_miembro();
                        encontrado = true;
                    }
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Miembros con ID: " + id);}
    }
    //10. Listar el nombre y apellido de desarrolladores que estén asignados a proyectos que tengan una duración superior a 6 meses
    // 6 meses  = 180 dias
    public void listar_desarrolladores(){
        boolean encontrado = false;
        for(int i=0;i<vPro.length;i++){
            if(vPro[i] != null && vPro[i].getDuracion()>=180){
                MiembrosEquipo[] miembros = vPro[i].getMiembro();
                for(int j=0;j<miembros.length;j++){
                    if(miembros[j]!=null && miembros[j].getRol().equalsIgnoreCase("Desarrollador")){
                        JOptionPane.showMessageDialog(null,"Nombre y Apellido: " + miembros[j].getNom_ape());
                        encontrado = true;
                    }
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Desarrolladores asignados a proyectos de mas de 6 meses");}
        
    }
}
