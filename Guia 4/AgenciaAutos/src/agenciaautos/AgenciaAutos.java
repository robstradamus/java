package agenciaautos;
import javax.swing.JOptionPane;
//Ejercicio finalizado
public class AgenciaAutos {

    public static void main(String[] args) {
        int cantidad,op;
        Agencias a = new Agencias();
        do{
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                    1) Emitir un listado de automóviles ordenado por precio
                    2) Emitir un listado de motocicletas ordenado por precio
                    3) Ingresar una marca y cantidad de puertas. Informar los datos de los automóviles con las características ingresadas.
                    4) Informar los datos de la motocicleta más cara
                    5) Informar los datos del automóvil más económico
                    6) Emitir un listado de motocicletas ordenado por la cantidad de cilindradas.
                    7) Ingresar un nombre y apellido y listar los datos del vehículo vendido.
                    8) Ingresar una marca y modelo, y eliminar todos los autos con las características ingresadas                                          
                    0) Salir
                    Ingrese una opcion:"""));
            switch(op){
                case 1: a.listado_automovil(); break;
                case 2: a.listado_moto(); break;
                case 3: String  marca = JOptionPane.showInputDialog("Ingrese marca del Automovil");
                        do{cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de puertas: "));
                        }while(cantidad<0);
                        a.caracteristica_auto(marca, cantidad); break;
                case 4: a.motocicleta_cara(); break;
                case 5: a.automovil_econ(); break;
                case 6: a.listado_moto_cc(); break;
                case 7: String nom = JOptionPane.showInputDialog("Ingrese Nombre y Apellido: ");
                        a.listado_nom_ape(nom); break;
                case 8: String marca1 = JOptionPane.showInputDialog("Ingrese Marca del Vehiculo: ");
                        String modelo1 = JOptionPane.showInputDialog("Ingrese Modelo del Vehiculo: ");
                        a.eliminar(marca1, modelo1); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null, "Ingrese una opcion valida"); break;
            }
        }while(op!=0);
    }
    
}
