package tienda;
// Ejercicio Finalizado
import javax.swing.JOptionPane;

public class Tienda {
    public static void main(String[] args) {
        int op;
        Catalogo c = new Catalogo();
        do{
            op=Integer.parseInt(JOptionPane.showInputDialog("""
            1) Listado de los productos de tipo ropa, ordenado de manera decreciente por el precio final
            2) Listado de los productos electrónicos, ordenado de manera decreciente por el precio final
            3) Listado de los productos de tipo alimento, ordenado de manera decreciente por el precio final
            4) Ingresar un origen de producto y listar los datos de los productos electrónicos con el origen ingresado.
            5) Buscar un producto que sea ropa y permitir modificar sus datos
            6) Buscar un producto electrónico y permitir modificar sus datos
            7) Buscar un producto de tipo alimento y permitir modificar sus datos    
            0) Salir del Programa                                                                                
            Ingrese una opcion: """));
            switch(op){
                case 1:
                    c.listado_ropa();
                    break;
                case 2:
                    c.listado_electronico();
                    break;
                case 3:
                    c.listado_electronico();
                    break;
                case 4:
                    String origen = JOptionPane.showInputDialog("Ingrese un origen: NACIONAL/IMPORTADO");
                    c.busqueda_origen(origen);
                    break;
                case 5:
                    String ropa = JOptionPane.showInputDialog("Ingrese nombre de Ropa a buscar: ");
                    c.busqueda_ropa(ropa);
                    break;
                case 6:
                    String electro = JOptionPane.showInputDialog("Ingrese nombre de Producto Electronico a buscar: ");
                    c.busqueda_electro(electro);
                    break;
                case 7:
                    String alimento = JOptionPane.showInputDialog("Ingrese nombre de alimento a buscar: ");
                    c.busqueda_alimento(alimento);
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null,"Saliendo del Programa");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion no valida. Intente nuevamente: ");
                    break;
            }
        }while(op !=0);
    }
    
}
