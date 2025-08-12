package tiendaelectronica;

import javax.swing.JOptionPane;

public class Inventario {
    Dispositivo vInven[];
    public Inventario(){
        int n;
        do{ n= Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Dispositivos a registrar: "));
        }while(n<0);
        vInven = new Dispositivo[n];
        
        for(int i=0;i<vInven.length;i++){
            vInven[i] = null;
        }
        
        for(int i=0;i<vInven.length;i++){
            boolean validar = false;
            int op;
            while(!validar){
                op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- SMARTPHONE                                          
                        2- LAPTOPS                                          
                        3- TABLETAS
                        Ingrese una opcion a registrar: """));
                switch(op){
                    case 1: 
                        Smartphone s = new Smartphone();
                        s.registrar_smartphone();
                        s.mostrar_smartphone();
                        vInven[i] = s;
                        validar = true;
                        break;
                    case 2:
                        Laptops l = new Laptops();
                        l.registrar_laptop();
                        l.mostrar_laptop();
                        vInven[i] = l;
                        validar = true;
                        break;
                    case 3:
                        Tabletas t = new Tabletas();
                        t.registrar_conectividad();
                        t.mostrar_conectividad();
                        vInven[i] = t;
                        validar = true;
                        break;
                    default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida");
                }
            }
        }
    }
    //1) Emitir un listado de smartphones ordenado por precio
    public void listado_smartphone(){
        Smartphone s1,s2;
        for(int i=0;i<vInven.length -1;i++){
            if(vInven[i] instanceof Smartphone){
                for(int j=i+1;j<vInven.length;j++){
                    if(vInven[j] instanceof Smartphone){
                        s1= (Smartphone) vInven[i];
                        s2 = (Smartphone) vInven[j];
                        if(s1.precio_final()>s2.precio_final()){
                            vInven[i] = s2;
                            vInven[j] = s1;
                            //s1=s2;
                        }
                    }
                }
                
            }
        }
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof Smartphone){
                Smartphone s3 = (Smartphone) vInven[i];
                s3.mostrar_smartphone();
            }
        }
        
    }
    //2) Emitir un listado de laptops ordenado por precio
    public void listado_laptops(){
        for(int i=0;i<vInven.length -1;i++){
            if(vInven[i] instanceof Laptops){
                for (int j=i+1;j<vInven.length; j++){
                    if(vInven[j] instanceof Laptops){
                        Laptops l1 = (Laptops) vInven[i];
                        Laptops l2 = (Laptops) vInven[j];
                        if(l1.precio_final()>l2.precio_final()){
                        vInven[i] = l2;
                        vInven[j] = l1;
                    }
                }
                }
            }
        }
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof Laptops){
                Laptops l3 = (Laptops) vInven[i];
                l3.mostrar_laptop();
            }
        }
    }
    //3) Emitir un listado de tablets ordenado por precio
    public void listado_tablets(){
        for(int i=0;i<vInven.length -1;i++){
            if(vInven[i] instanceof Tabletas){
                for(int j=i+1;j<vInven.length;j++){
                    if(vInven[j] instanceof Tabletas){
                        Tabletas t1 = (Tabletas) vInven[i];
                        Tabletas t2 = (Tabletas) vInven[j];
                        if(t1.precio_final()>t2.precio_final()){
                            vInven[i] = t2;
                            vInven[j] = t1;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof Tabletas){
                Tabletas t3 = (Tabletas) vInven[i];
                t3.mostrar_conectividad();
            }
        }
    }
    //4) Determinar la cantidad de smartphones con cámara frontal y cámara teleobjetivo disponibles. (2 cantidades)
    public void cantidad_smartphone(){
        int cont=0; // Camara Frontal
        int cont1 = 0; // Camara Teleobjetivo
            for(int i=0;i<vInven.length;i++){
                if(vInven[i] instanceof Smartphone){
                    Smartphone s1 = (Smartphone) vInven[i];
                    if(s1.getCam_front().equalsIgnoreCase("Si")){cont++;}
                    if(s1.getCam_tele().equalsIgnoreCase("Si")){cont1++;}
                }
            }
            JOptionPane.showMessageDialog(null,"Cantidad de Smartphone con Camara Frontal: " + cont);
            JOptionPane.showMessageDialog(null,"Cantidad de Smartphone con Camara Teleobjetivo: " + cont1);
    }
    //5) Informar los datos de la laptop con pantalla grande y que tenga el precio más económico
    public void datos_laptops(){
        Laptops economica = null;
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof Laptops){
                Laptops l1 = (Laptops) vInven[i];
                if(l1.getTam_pantalla().equalsIgnoreCase("Grande")){
                    if(economica ==null || l1.precio_final()<economica.precio_final()){
                        economica = l1;
                    }
                }
            }
        }
        if(economica!=null){
            economica.mostrar_laptop();
        }
        else{JOptionPane.showMessageDialog(null,"No hay laptops con pantalla Grande disponibles.");}
    }
    //6) Determinar la cantidad de laptops por cada tipo de memoria RAM.
    public void cantidad_ram(){
        int ram4=0,ram8=0,ram16=0,ram32=0;
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof Laptops){
                Laptops l1 = (Laptops) vInven[i];
                switch(l1.getMemoria_ram()){
                    case 4: ram4++; break;
                    case 8: ram8++; break;
                    case 16: ram16++; break;
                    case 32: ram32++; break;
                    default: break;
                }
            }
        }
        JOptionPane.showMessageDialog(null,"Cantidad de Laptops con 4GB de Memoria RAM: " + ram4);
        JOptionPane.showMessageDialog(null,"Cantidad de Laptops con 8GB de Memoria RAM: " + ram8);
        JOptionPane.showMessageDialog(null,"Cantidad de Laptops con 16GB de Memoria RAM: " + ram16);
        JOptionPane.showMessageDialog(null,"Cantidad de Laptops con 32GB de Memoria RAM: " + ram32);
    }
    //7) Mostrar los datos de todas las tablets con conectividad 4G. Incluir datos del cargador
    public void mostrar_tabletConectividad(){
        for(int i=0;i<vInven.length;i++){
            if(vInven[i] instanceof  Tabletas){
                Tabletas t = (Tabletas) vInven[i];
                if(t.getConectividad().equalsIgnoreCase("4g")){
                    t.mostrar_conectividad();
                }
            }
        }
    }
    //8) Buscar un dispositivo electrónico por su marca y modelo y permitir modificar todos sus datos
    public void busqueda_dispositivo(String marca, String modelo){
        boolean encontrado = false;
        for(int i=0;i<vInven.length;i++){
            if(vInven[i].getMarca().equalsIgnoreCase(marca) && vInven[i].getModelo().equalsIgnoreCase(modelo)){
                if(vInven[i] instanceof  Smartphone){
                    Smartphone s = (Smartphone) vInven[i];
                    s.modificar_smartphone();
                    JOptionPane.showMessageDialog(null,"Modificado con exito");
                    s.modificar_smartphone();
                    encontrado = true;
                }else if(vInven[i] instanceof Laptops){
                    Laptops l = (Laptops) vInven[i];
                    l.modificar_laptop();
                    JOptionPane.showMessageDialog(null,"Modificado con exito");
                    l.mostrar_laptop();
                    encontrado = true;
                }else if(vInven[i] instanceof Tabletas){
                    Tabletas t =(Tabletas) vInven[i];
                    t.modificar_tablet();
                    JOptionPane.showMessageDialog(null,"Modificado con exito");
                    t.mostrar_conectividad();
                    encontrado = true;
                }
                //break;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Dispositivos Electronico con la marca: " + marca + "; y modelo: " + modelo);}
    }
    //9) Buscar un dispositivo electrónico por su marca y modelo y eliminarlo.
    public void eliminar_dispositivo(String marca, String modelo){
        boolean encontrado = false;
        for(int i=0;i<vInven.length;i++){
            if(vInven[i].getMarca().equalsIgnoreCase(marca) && vInven[i].getModelo().equalsIgnoreCase(modelo)){
                if(vInven[i] instanceof Smartphone){
                    Smartphone s = (Smartphone) vInven[i];
                    s.eliminar_smartphone();
                    JOptionPane.showMessageDialog(null,"Samartphone eliminado correctamente");
                    encontrado = true;
                }else if(vInven[i] instanceof Laptops){
                    Laptops l = (Laptops) vInven[i];
                    l.eliminar_laptop();
                    JOptionPane.showMessageDialog(null,"Laptop eliminada correctamente");
                    encontrado = true;
                }else if(vInven[i] instanceof Tabletas){
                    Tabletas t = (Tabletas) vInven[i];
                    t.eliminar_tablet();
                    JOptionPane.showMessageDialog(null,"Tablet eliminada correctamente");
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Dispositivos Electronico con la marca: " + marca + "; y modelo: " + modelo);}
    }
    //10) Emitir un listado de todos los dispositivos electrónicos que usen cargador de tipo rápido.
    public void cargador_rapido(){
        boolean  encontrado = false;
        for(int i=0;i<vInven.length;i++){
            if(vInven[i].getCargador().getTipo().equalsIgnoreCase("Rapido")){
                if(vInven[i] instanceof Smartphone){
                    Smartphone s = (Smartphone) vInven[i];
                    s.mostrar_smartphone();
                    encontrado = true;
                }else if(vInven[i] instanceof Laptops){
                    Laptops l = (Laptops) vInven[i];
                    l.mostrar_laptop();
                    encontrado = true;
                }else if(vInven[i] instanceof Tabletas){
                    Tabletas t = (Tabletas) vInven[i];
                    t.mostrar_conectividad();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Dispositivos Electronicos con cargador tipo Rapido");}
    }
    //11) Determinar la cantidad de productos electrónicos con cargadores de cada potencia. (6 cantidades)
    public void tipo_potencia(){
        int p1=0,p2=0,p3=0,p4=0,p5=0,p6=0;
        for(int i=0;i<vInven.length;i++){
            switch(vInven[i].getCargador().getPotencia()){
                case 5: p1++; break;
                case 10: p2++; break;
                case 15: p3++; break;
                case 25: p4++; break;
                case 45: p5++; break;
                case 100: p6++; break;
                default: break;
            }
        }
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 5W de Potencia: " + p1);
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 10W de Potencia: " + p2);
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 15W de Potencia: " + p3);
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 25W de Potencia: " + p4);
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 45W de Potencia: " + p5);
        JOptionPane.showMessageDialog(null,"Cantidad de Productos Electronicos con Cargadores de 100W de Potencia: " + p6);
    }
}
