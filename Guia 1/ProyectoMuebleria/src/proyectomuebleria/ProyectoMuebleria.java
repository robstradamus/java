package proyectomuebleria;
import javax.swing.JOptionPane;
// Finalizado al 100% (creo)
public class ProyectoMuebleria {
    public static Mueble vM[];
    public static void main(String[] args) {
        ProyectoMuebleria p = new ProyectoMuebleria();
        int op,n;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Muebles a registrar: "));
        }while(n<0);
        // Inizializar Vector
        vM = new Mueble[n];
        // Carga de Datos en el Vector
        for(int i=0;i<vM.length;i++){
            Mueble m = new Mueble();
            m.registrar_mueble();
            m.mostrar_mueble();
            vM[i] = m;
        }
        // Menu de Opciones
        do{op = Integer.parseInt(JOptionPane.showInputDialog("""
            1) Registrar n muebles. El precio de venta deberá calcularse, de tal manera que permita obtener un beneficio del 30% sobre el precio de compra. Además inicialmente no se 
            registran muebles en oferta.
            2) Calcular e informar el precio de venta, sabiendo que deberá obtener una ganancia del 40% respecto del precio de compra.
            3) Cantidad de muebles por origen
            4) Listado de muebles ordenados por el origen
            5) Buscar un mueble por su descripción y actualizar sus datos
            6) Buscar un mueble por su descripción y eliminarlo
            7) Registrar en oferta a muebles de color blanco de origen nacional, disminuyendo su precio de venta en 5%.
            8) Listar los muebles que necesiten reposición. Un mueble necesita reposición si su stock es menor a 5 unidades.
            9) Listado de muebles que se encuentren en oferta
            10) Finalizar la oferta de un mueble.
            11) Incrementar utilidad en un 8% para todos los muebles que no figuren registrados en oferta.
            0) Salir                                                                                 
            Ingrese una opcion: """));
            switch(op){
                case 1: p.registrar_muebles(); break;
                case 2: p.precio_venta(); break;
                case 3: p.cantidadXorigen(); break;
                case 4: p.mueblesXorigen(); break;
                case 5: String desc = JOptionPane.showInputDialog("Ingrese Descripcion del Mueble a buscar: ");
                        p.busquedaXdescripcion(desc); break;
                case 6: String d = JOptionPane.showInputDialog("Ingrese Descripcion del Mueble a buscar: ");
                        p.eliminar_mueble(d); break;
                case 7: p.ofertaMblanco(); break;
                case 8: p.reposicion_muebles(); break;
                case 9: p.mueblesEnOfertas(); break;
                case 10: p.finalizar_oferta(); break;
                case 11: p.incrementar_precio(); break;
                case 0: JOptionPane.showMessageDialog(null,"Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }while(op!=0);
    }
    //1) Registrar n muebles. El precio de venta deberá calcularse, de tal manera que permita obtener un beneficio del 30% sobre el precio de compra. Además inicialmente no se registran muebles en oferta.
    public void registrar_muebles(){
        int n;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Muebles a registrar: "));
        }while(n<0);
        if(vM == null){ // Inicializa el vector por si no esta inicializado, si lo esta pasa a la siguiente condicion
           vM = new Mueble[n]; 
        }
        else{
            Mueble[] newvM = new Mueble[vM.length + n]; // Expande el vector para incluir los nuevos registros
            for(int i=0;i<vM.length;i++){
                newvM[i] = vM[i]; // Copiar los registros existentes al nuevo vector
            }
            vM = newvM;
        }
        for(int i=0;i<vM.length;i++){
            if(vM[i]== null){
                Mueble m1 = new Mueble();
                m1.registrar_mueble();
                float precio_venta = m1.getPrecio() + m1.getPrecio() * 0.30f;
                m1.setPrecio(precio_venta);
                m1.setOferta("No");
                m1.mostrar_mueble();
                vM[i] = m1;
            }
        }
    }
    // 2) Calcular e informar el precio de venta, sabiendo que deberá obtener una ganancia del 40% respecto del precio de compra.
    public void precio_venta(){
        for(int i=0;i<vM.length;i++){
            float precio_nuevo = vM[i].getPrecio() + vM[i].getPrecio() * 0.40f;
            vM[i].mostrar_mueble();
            JOptionPane.showMessageDialog(null,"Precio de venta del Mueble: " + precio_nuevo);
        }
    }
    //3) Cantidad de muebles por origen
    public void cantidadXorigen(){
       int contN=0,contI=0;
       for(int i=0;i<vM.length;i++){
           if(vM[i].getOrigen().equalsIgnoreCase("Nacional")) contN++;
           if(vM[i].getOrigen().equalsIgnoreCase("Importado")) contI++;
       }
       JOptionPane.showMessageDialog(null,"Cantidad de Muebles de Origen Nacional: " + contN);
       JOptionPane.showMessageDialog(null,"Cantidad de Muebles de Origen Importado: " + contI);
   } 
    //4) Listado de muebles ordenados por el origen
    public void mueblesXorigen(){
    // Origen Nacional
        for(int i=0;i<vM.length;i++){
            if(vM[i].getOrigen().equalsIgnoreCase("Nacional")){
                JOptionPane.showMessageDialog(null,"Orirgen Nacional");
                vM[i].mostrar_mueble();
            }
    // Origen Importado
            else if(vM[i].getOrigen().equalsIgnoreCase("Importado")){
                JOptionPane.showMessageDialog(null,"Origen Importado");
                vM[i].mostrar_mueble();
            }
        }
    }
    //5) Buscar un mueble por su descripción y actualizar sus datos
    public void busquedaXdescripcion(String descripcion){
        boolean encontrado = false;
        for(int i=0;i<vM.length;i++){
            if(vM[i].getDescripcion().equalsIgnoreCase(descripcion)){
                vM[i].modificar_mueble();
                JOptionPane.showMessageDialog(null,"Mueble modificado con exito");
                vM[i].mostrar_mueble();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron muebles con la siquiente Descripcion: " + descripcion);}
    }
    //6) Buscar un mueble por su descripción y eliminarlo
    public void eliminar_mueble(String descripcion){
        boolean encontrado = false;
        for(int i=0;i<vM.length;i++){
            if(vM[i].getDescripcion().equalsIgnoreCase(descripcion)){
                vM[i].eliminar_mueble();
                JOptionPane.showMessageDialog(null,"Mueble eliminado correctamente");
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Muebles con la siguiente Descripcion: " + descripcion);}
    }
    //7) Registrar en oferta a muebles de color blanco de origen nacional, disminuyendo su precio de venta en 5%.
    public void ofertaMblanco(){
        for(int i=0;i<vM.length;i++){
            if(vM[i].getColor().equalsIgnoreCase("Blanco") && vM[i].getOrigen().equalsIgnoreCase("Nacional")){
                float total = vM[i].getPrecio() - vM[i].getPrecio() * 0.05f;
                vM[i].setPrecio(total);
                JOptionPane.showMessageDialog(null,"Muebles de Color de origen Nacional en Oferta: Nuevo Precio" + total);
                vM[i].mostrar_mueble();
            }
        }
    }
    // 8) Listar los muebles que necesiten reposición. Un mueble necesita reposición si su stock es menor a 5 unidades.
    public void reposicion_muebles(){
        for(int i=0;i<vM.length;i++){
            if(vM[i].getStock()<5){
                JOptionPane.showMessageDialog(null,"Muebles que necesitan reposicion");
                vM[i].mostrar_mueble();
            }
        }
    }
    //9) Listado de muebles que se encuentren en oferta
    public void mueblesEnOfertas(){
        boolean encontrado = false;
        for(int i=0;i<vM.length;i++){
            if(vM[i].getOferta().equalsIgnoreCase("Si")){
                JOptionPane.showMessageDialog(null,"Muebles en Ofertas");
                vM[i].mostrar_mueble();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Muebles en Ofertas");}
    }
    // 10) Finalizar la oferta de un mueble.
    public void finalizar_oferta(){
        for(int i=0;i<vM.length;i++){
            if(vM[i].getOferta().equalsIgnoreCase("Si")){
                String fin_oferta = "No";
                vM[i].setOferta(fin_oferta);
                JOptionPane.showMessageDialog(null,"Oferta Finalizada");
                vM[i].mostrar_mueble();
            }
        }
    }
    //11) Incrementar utilidad en un 8% para todos los muebles que no figuren registrados en oferta.
    public void incrementar_precio(){
        for(int i=0;i<vM.length;i++){
            if(vM[i].getOferta().equalsIgnoreCase("No")){
                float precio_nuevo = vM[i].getPrecio() + vM[i].getPrecio()*0.08f;
                vM[i].setPrecio(precio_nuevo);
                JOptionPane.showMessageDialog(null,"Utilidad Incrementada 8%: Precio Nuevo: " + precio_nuevo);
                vM[i].mostrar_mueble();
            }
        }
    }
}