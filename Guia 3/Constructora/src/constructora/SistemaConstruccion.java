package constructora;
import javax.swing.JOptionPane;
// Finalizado
public class SistemaConstruccion {

    public static void main(String[] args) {
        int op;
        Constructora c = new Constructora();
        do{ op = Integer.parseInt(JOptionPane.showInputDialog("""                                             
            1) Informar los datos de la vivienda que tiene la mayor superficie edificada
            2) Determinar la cantidad de casas que se construyeron
            3) Determinar la cantidad de locales comerciales que se construyeron
            4) Informar los datos de la/s casa/s que tengan “x” habitaciones. Esta cantidad deberá ser ingresada por teclado
            5) Emitir un listado de los locales comerciales ordenados por la cantidad de oficinas
            6) Buscar una casa y permitir modificar sus datos
            7) Buscar un local comercial y permitir modificar sus datos
            0) Salir                                                                                        
            Ingrese una opcion: """));
            switch(op){
                case 1: c.max_supEdificada(); break;
                case 2: c.cantidad_Casa(); break;
                case 3: c.cantidad_LocalC(); break;
                case 4: int cant = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Habitaciones: "));
                        c.cant_hab(cant); break;
                case 5: c.list_oficina(); break;
                case 6: int codCasa = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Codigo de Casa a buscar: "));
                        c.modificar_casa(codCasa); break;
                case 7: int codLocal = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Codigo de Local Comercial a buscar: "));
                        c.modificar_localC(codLocal); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }while(op!=0);
    }
    
}
