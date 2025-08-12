package gestionveterinaria;

import java.text.ParseException;
import javax.swing.JOptionPane;

public class GestionVeterinaria {

    public static void main(String[] args) throws ParseException {
        int op;
        Atencion atencion = new Atencion();
        atencion.registrarAtencion();
        do{
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                    *** MENU GESTION VETERINARIA ***                                          
                    1. Listado de todas las atenciones médicas de la veterinaria 
                    2. Ingresar una especie y ciudad. Listar el nombre, edad y dirección de las mascotas que cumplan con el criterio de búsqueda  
                    3. Listar los datos de los clientes que tienen perros o gatos de hasta 6 meses. 
                    4. Buscar un cliente por su nombre y apellido y listar los datos de todas las atenciones registradas en el año en curso. 
                    5. Listar los datos de los clientes que tienen más de 4 mascotas.
                    6. Ingresar una especie y determinar la cantidad de mascotas de dicha especie por ciudad. 
                    7. Registrar una nueva atención médica 
                    8. Buscar una atención y eliminarla 
                    9. Buscar una atención y modificarla  
                    0. Salir                                           
                    Ingrese una opcion: """));
            switch(op){
                case 1: atencion.mostrarAtencion(); break;
                case 2: String especie = JOptionPane.showInputDialog("Ingrese una especie: ");
                        String ciudiad = JOptionPane.showInputDialog("Ingrese una Ciudad: ");
                        atencion.mostrarEspecieCiudad(especie, ciudiad); break;
                case 3: atencion.cant_meses(); break;
                case 4: JOptionPane.showMessageDialog(null,"En mantenimiento");
                    break;
                case 5: JOptionPane.showMessageDialog(null,"En mantenimiento");
                    break;
                case 6: JOptionPane.showMessageDialog(null,"En mantenimiento");
                    break;
                case 7:
                    Atencion a = new Atencion();
                    a.registrarAtencion();
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
    
        }while(op != 0);
    }
}
