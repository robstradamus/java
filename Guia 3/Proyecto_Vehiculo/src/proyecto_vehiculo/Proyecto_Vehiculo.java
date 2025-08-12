package proyecto_vehiculo;
import javax.swing.JOptionPane;
// Finalizar Punto 6
public class Proyecto_Vehiculo {
    public static void main(String[] args) {
        int op;
        Autos auto = new Autos();
        do{ 
            op = Integer.parseInt(JOptionPane.showInputDialog("""
            1) Datos del automóvil más caro 
            2) Datos de los autos con tres puertas. 
            3) Listado de bicicletas ordenados en forma decreciente según la cantidad de cambios 
            4) Importe total de la empresa en concepto de autos. 
            5) Importe total de la empresa en concepto de bicicletas. 
            6) Informar el nombre de los automóviles, cuyo stock supera un valor “x”. El mismo deberá  ser ingresado por teclado. 16:30 a 19:30 
            7) Buscar un automóvil y permitir modificar sus datos 
            8) Buscar una bicicleta y permitir modificar sus datos  
            0) Salir                                                                                          
            Ingrese una opcion: """));
            switch(op){
                case 1: auto.automovil_caro(); break;
                case 2: auto.automovil_puertas(); break;
                case 3: auto.listado_bicicletas(); break;
                case 4: auto.importe_totalAutos(); break;
                case 5: auto.importe_totalB(); break;
                case 6: JOptionPane.showMessageDialog(null,"En mantenimineto"); break;
                case 7: String denominacion = JOptionPane.showInputDialog("Ingrese denominacion a buscar: ");
                        auto.buscar_automovil(denominacion); break;
                case 8: String denominacion1 = JOptionPane.showInputDialog("Ingrese denominacion a buscar: ");
                        auto.buscar_bicicleta(denominacion1); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }while(op!=0);
    }
}
