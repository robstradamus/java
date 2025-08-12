package tienda;

import javax.swing.JOptionPane;

public class Catalogo {
    Producto vProducto[];
    Catalogo(){
        int n;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de productos a registrar: "));
        }while(n<0);
        //inicializar el vector
        vProducto = new Producto[n];
        
        for(int i=0;i<vProducto.length;i++){
            vProducto[i]= null;
        }
               
        for(int i=0;i<vProducto.length;i++){
            boolean validar = false;
            int op;
            while(!validar){
            op = Integer.parseInt(JOptionPane.showInputDialog("1- ALIMENTO"
            +"\n 2- ROPA"
            +"\n 3- ELECTRONICO"
            +"\n Ingrese una opcion: "));
                if(op==1){
                    Alimento a = new Alimento();
                    a.registrar();
                    vProducto[i] = a;
                    validar = true;
                }
                else if(op==2){
                    Ropa r = new Ropa();
                    r.registrar();
                    vProducto[i] = r;
                    validar = true;
                }
                else if(op ==3){
                    Electronico e = new Electronico();
                    e.registrar();
                    vProducto[i] = e;
                    validar = true;
                }
                else{JOptionPane.showMessageDialog(null,"Ingrese una opcion valida");}
            }
        }
    }
    //1) Listado de los productos de tipo ropa, ordenado de manera decreciente por el precio final
    public void listado_ropa(){
        Ropa r1, r2;
        for(int i=0;i<vProducto.length - 1;i++){
            if(vProducto[i] instanceof Ropa){
                r1 = (Ropa) vProducto[i];
                for(int j = i+1;j<vProducto.length;j++){
                    if(vProducto[j] instanceof Ropa){
                        r2 = (Ropa) vProducto[j];
                        if(r1.precio_final()<r2.precio_final()){
                            vProducto[i] = r2;
                            vProducto[j] = r1;
                            r1=r2;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Ropa){
                vProducto[i].mostrar();
            }
        }
    }
    //2) Listado de los productos electrónicos, ordenado de manera decreciente por el precio final
    public void listado_electronico(){
        Electronico e1,e2;
        for(int i=0;i<vProducto.length -1;i++){
            if(vProducto[i] instanceof Electronico){
                e1 = (Electronico) vProducto[i];
                for(int j=i+1;j<vProducto.length;j++){
                    if(vProducto[j] instanceof Electronico){
                        e2 = (Electronico) vProducto[j];
                        if(e1.precio_final()<e2.precio_final()){
                            vProducto[i] = e2;
                            vProducto[j] = e1;
                            e1=e2;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Electronico){
                vProducto[i].mostrar();
            }
        }
    }
    //3) Listado de los productos de tipo alimento, ordenado de manera decreciente por el precio final
    public void listado_alimento(){
        Alimento a1, a2;
        for(int i=0;i<vProducto.length -1; i++){
            if(vProducto[i] instanceof Alimento){
                a1 = (Alimento) vProducto[i];
                for(int j=i+1;j<vProducto.length;j++){
                    if(vProducto[j] instanceof Alimento){
                        a2 = (Alimento) vProducto[j];
                        if(a1.precio_final()<a2.precio_final()){
                            vProducto[i] = a2;
                            vProducto[j] = a1;
                            a1=a2;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vProducto.length;i++){
            vProducto[i].mostrar();
        }
    }
    //4) Ingresar un origen de producto y listar los datos de los productos electrónicos con el origen ingresado.
    
    public void busqueda_origen(String origen){
        Electronico e;
        boolean encontrado = false;
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Electronico){
                e = (Electronico) vProducto[i];
                if(e.getOrigen().equalsIgnoreCase(origen)){
                    e.mostrar();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se econtraron productos Electronicos con el origen: " + origen);}
    }
    //5) Buscar un producto que sea ropa y permitir modificar sus datos
    public void busqueda_ropa(String ropa){
        Ropa r;
        boolean encontrado = false;
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Ropa){
              r = (Ropa) vProducto[i];
              if(r.getNombre().equalsIgnoreCase(ropa)){
                r.modificar();
                JOptionPane.showMessageDialog(null,"Producto modificado con exito");
                encontrado = true;
              }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Ropas registradas con nombre: " + ropa);}
    }   
    // 6) Buscar un producto electrónico y permitir modificar sus datos
    public void busqueda_electro(String electro){
        Electronico e;
        boolean encontrado = false;
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Electronico){
                e = (Electronico) vProducto[i];
                if(e.getNombre().equalsIgnoreCase(electro)){
                    e.modificar();
                    JOptionPane.showMessageDialog(null,"Producto modificado con exito");
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Productos Electronicos registrados con nombre: " + electro);}
    }
    //7) Buscar un producto de tipo alimento y permitir modificar sus datos 
    public void busqueda_alimento(String alimento){
        Alimento a;
        boolean encontrado = false;
        for(int i=0;i<vProducto.length;i++){
            if(vProducto[i] instanceof Alimento){
                a=(Alimento) vProducto[i];
                if(a.getNombre().equalsIgnoreCase(alimento)){
                    a.modificar();
                    JOptionPane.showMessageDialog(null,"Producto modificado con exito");
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Alimentos registrados con nombre: " + alimento);}
    }
}
