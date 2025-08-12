package restaurante;
import javax.swing.JOptionPane;
// Finalizado al 100% (eso creo)
public class Restaurante {
    public static void main(String[] args) {
        int op;
        Carta c = new Carta();        
        do{
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                1) Emitir un listado de los platos principales, ordenados en forma decreciente por el tiempo de demora. 
                2) Ingresar un tipo de pasta, e informar todos los datos del plato principal 
                3) Buscar los datos de los postres, a partir del tipo de postre ingresado por teclado. 
                4) Buscar un plato y permitir modificar sus datos
                0) Salir                                              
                Ingrese una Opcion: """));
            
            switch(op){
                case 1: c.forma_decreciente(); break;             
                case 2: String pasta = JOptionPane.showInputDialog("Ingrese el tipo de pasta a buscar: ");
                        c.pasta(pasta);break;
                case 3: String postre = JOptionPane.showInputDialog("Ingrese Tipo de Postre a buscar");
                        c.postre(postre); break;
                case 4: String plato = JOptionPane.showInputDialog("Ingrese un Plato a buscar");
                        c.modificar_plato(plato); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null, "Ingrese una opcion valida"); break;
            }
        }while(op!=0);
    }
}
