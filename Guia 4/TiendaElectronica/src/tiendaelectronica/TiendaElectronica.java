package tiendaelectronica;
// Ejercicio Finalizado
import javax.swing.JOptionPane;

public class TiendaElectronica {

    public static void main(String[] args) {
        int op;
        Inventario i = new Inventario();
        do{op = Integer.parseInt(JOptionPane.showInputDialog("""
            1) Emitir un listado de smartphones ordenado por precio
            2) Emitir un listado de laptops ordenado por precio
            3) Emitir un listado de tablets ordenado por precio
            4) Determinar la cantidad de smartphones con cámara frontal y cámara teleobjetivo disponibles. (2 cantidades)
            5) Informar los datos de la laptop con pantalla grande y que tenga el precio más económico
            6) Determinar la cantidad de laptops por cada tipo de memoria RAM.
            7) Mostrar los datos de todas las tablets con conectividad 4G. Incluir datos del cargador
            8) Buscar un dispositivo electrónico por su marca y modelo y permitir modificar todos sus datos
            9) Buscar un dispositivo electrónico por su marca y modelo y eliminarlo.
            10) Emitir un listado de todos los dispositivos electrónicos que usen cargador de tipo rápido.
            11) Determinar la cantidad de productos electrónicos con cargadores de cada potencia. (6 cantidades) 
            0) Salir                                                                                     
            Ingrese una opcion: """));
            switch(op){
                case 1: i.listado_smartphone(); break;
                case 2: i.listado_laptops(); break;
                case 3: i.listado_tablets(); break;
                case 4: i.cantidad_smartphone(); break;
                case 5: i.datos_laptops(); break;
                case 6: i.cantidad_ram(); break;
                case 7: i.mostrar_tabletConectividad(); break;
                case 8: String marca = JOptionPane.showInputDialog("Ingrese Marca del Dispositivo Electronico: ");
                        String modelo = JOptionPane.showInputDialog("Ingrese Modelo del Dispositivo Electronico: ");
                        i.busqueda_dispositivo(marca, modelo); break;
                case 9: String ma = JOptionPane.showInputDialog("Ingrese Marca del Dispositivo Electronico: ");
                        String mo = JOptionPane.showInputDialog("Ingrese Modelo del Dispositivo Electronico: ");
                        i.eliminar_dispositivo(ma,mo); break;
                case 10: i.cargador_rapido(); break;
                case 11: i.tipo_potencia(); break;
                case 0: JOptionPane.showMessageDialog(null, "Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }while(op!=0);
    }
    
}
