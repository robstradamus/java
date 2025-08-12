package constructora;

import javax.swing.JOptionPane;

public class Constructora {
    Vivienda vV[];
    public Constructora(){
        int n,op;
        do{ n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Cantidad de Vivienda a registrar"));}while(n<0);
        vV = new Vivienda[n];
        
        for(int i=0;i<vV.length;i++){
            vV[i]=null;
        }
        for(int i=0;i<vV.length;i++){
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- CASA                                      
                        2- LOCAL COMERCIAL                                      
                        Ingrese una opcion a registrar"""));
            switch(op){
                case 1: 
                    Casa c = new Casa();
                    c.registrar_casa();
                    c.mostrar_casa();
                    vV[i] = c;
                    break;
                case 2:
                    LocalComercial l = new LocalComercial();
                    l.registrar_localC();
                    l.mostrar_localC();
                    vV[i] = l;
                    break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }
    }
    //1) Informar los datos de la vivienda que tiene la mayor superficie edificada
    public void max_supEdificada(){
        int maySup =0;
        for(int i=0;i<vV.length;i++){
            if(vV[i].getSup_edificada()>vV[maySup].getSup_edificada()){
                maySup = i;
            }
        }
        JOptionPane.showMessageDialog(null,"Vivienda con Mayor Superficie Edificada");
        vV[maySup].mostrar_vivienda();
    }
    //2) Determinar la cantidad de casas que se construyeron
    public void cantidad_Casa(){
        int cant = 0;
        for(int i=0; i<vV.length;i++){
            if(vV[i] instanceof Casa){
                cant++;
            }
        }
        JOptionPane.showMessageDialog(null,"Cantidad de Casas Construidas: " + cant);
    }
    //3) Determinar la cantidad de locales comerciales que se construyeron
    public void cantidad_LocalC(){
        int cant = 0;
        for(int i=0;i<vV.length;i++){
            if(vV[i] instanceof LocalComercial){
                cant++;
            }
        }
        JOptionPane.showMessageDialog(null,"Cantidad de Local Comercial construidos: " + cant);
    }
    //4) Informar los datos de la/s casa/s que tengan “x” habitaciones. Esta cantidad deberá ser ingresada por teclado
    public void cant_hab(int cant){
        boolean encontrado = false;
        for(int i=0;i<vV.length;i++){
            if(vV[i] instanceof Casa){
                Casa c = (Casa) vV[i];
                if(c.getCant_hab() == cant){
                    c.mostrar_casa();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay habitaciones con: " + cant + " Cantidades");}
    }
    //5) Emitir un listado de los locales comerciales ordenados por la cantidad de oficinas
    public void list_oficina(){
        for(int i=0;i<vV.length -1;i++){
            if(vV[i] instanceof LocalComercial){
                LocalComercial l1 = (LocalComercial) vV[i];
                for(int j=i+1;j<vV.length;j++){
                    if(vV[j] instanceof LocalComercial){
                        LocalComercial l2 = (LocalComercial) vV[j];
                        if(l1.getCant_oficina()<l2.getCant_oficina()){
                            vV[i] = l2;
                            vV[j] = l1;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vV.length;i++){
            if(vV[i] instanceof LocalComercial){
                LocalComercial l3 = (LocalComercial) vV[i];
                l3.mostrar_localC();
            }
        }
    }
    //6) Buscar una casa y permitir modificar sus datos
    public void modificar_casa(int id){
        boolean encontrado = false;
        for(int i=0;i<vV.length;i++){
            if(vV[i] instanceof Casa){
                Casa c = (Casa) vV[i];
                if(c.getCod_vivienda() == id){
                    c.modificar_casa();
                    JOptionPane.showMessageDialog(null,"Datos Modificados");
                    c.mostrar_casa();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontró Codigo de Casa" + id);}
    }
    //7) Buscar un local comercial y permitir modificar sus datos
    public void modificar_localC(int id){
        boolean encontrado = false;
        for(int i=0;i<vV.length;i++){
            if(vV[i] instanceof LocalComercial){
                LocalComercial l = (LocalComercial) vV[i];
                if(l.getCod_vivienda() == id){
                    l.modificar_localC();
                    JOptionPane.showMessageDialog(null,"Datos Modificados");
                    l.mostrar_localC();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontró Codigo de Local Comerical: " + id);}
    }
}
