package proyecto_vehiculo;

import javax.swing.JOptionPane;

public class Autos {
    Vehiculo vecV[];
    
    Autos(){
        int n,i;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese catidad de Vehiculos a regoistrar: "));}while(n<0);
        
        vecV = new Vehiculo[n];
        for(i=0; i<vecV.length;i++){
            vecV[i] = null;
        }
        for(i=0; i<vecV.length;i++){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- Registrar Automovil
                        2- Registrar Bicileta                                                            
                        Ingrese una opcion: """));
            switch(op){
                case 1:
                    Automovil a = new Automovil();
                    a.registrar_automovil();
                    vecV[i] = a; break;
                case 2:
                    Bicicleta b = new Bicicleta();
                    b.registrar_bicicleta();
                    vecV[i] = b; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta"); break;
            }
        }
    }
    //1) Datos del automóvil más caro 
    public void automovil_caro(){
        Automovil caro = null;
        int i;
       for(i=0; i<vecV.length; i++){
           if(vecV[i] instanceof Automovil){
               if(caro == null || caro.getPrecio()> caro.getPrecio()){
                   caro = (Automovil) vecV[i];
                   caro.mostrar_automovil();
               }
           }else{
               JOptionPane.showMessageDialog(null,"No se econtraron automoviles");
           }
       }
    }
    //2) Datos de los autos con tres puertas. 
    public void automovil_puertas(){
        Automovil puerta = null;
        boolean encontrado = false;
        int i;
        for (i=0;i<vecV.length;i++){
            if(vecV[i] instanceof Automovil){
            puerta = (Automovil) vecV[i];
                if(puerta.getCant_puertas() == 3){
                    puerta.mostrar_automovil();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron vehiculos con tres puertas");}
    }
    //3) Listado de bicicletas ordenados en forma decreciente según la cantidad de cambios 
    public void listado_bicicletas(){
        boolean encontrado = false;
        for(int i=0;i<vecV.length -1; i++){
            if(vecV[i] instanceof Bicicleta){
                Bicicleta b1 = (Bicicleta) vecV[i];
                for(int j=i+1;j<vecV.length;j++){
                    if(vecV[j] instanceof Bicicleta){
                        Bicicleta b2 = (Bicicleta) vecV[j];
                        if(b1.getCant_cambios() < b2.getCant_cambios()){
                            vecV[i] = b2;
                            vecV[j] = b1;
                            b1 = b2;
                            encontrado = true;
                        }
                    }
                }
            } 
        }
        for(int i=0;i<vecV.length;i++){
            if(vecV[i] instanceof Bicicleta){
                Bicicleta b3 = (Bicicleta) vecV[i];
                b3.mostrar_bicicleta();
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Bicicletas registradas");}
    }
    //4) Importe total de la empresa en concepto de autos.
    public float importe_totalAutos(){
        float total = 0;
        for(int i=0; i<vecV.length -1;i++){
            if(vecV[i] instanceof Automovil){
                Automovil a1 = (Automovil) vecV[i];
                total += a1.getPrecio();
            }
        }
        JOptionPane.showMessageDialog(null,"Importe Total de Autos: " + total);
        return total;
    }
    //5) Importe total de la empresa en concepto de bicicletas.
    public float importe_totalB(){
        float total = 0;
        for(int i=0;i<vecV.length;i++){
            if(vecV[i] instanceof Bicicleta){
                Bicicleta b = (Bicicleta) vecV[i];
                total += b.getPrecio();
            }
        }
        JOptionPane.showMessageDialog(null,"Importe Total de Bicicletas: " + total);
        return total;
    }
    //7)Buscar un automóvil y permitir modificar sus datos 
    public void buscar_automovil(String denominacion){
        Automovil a = null;
        boolean encontrado = false;
        int i;
        for(i=0;i<vecV.length;i++){
            if(vecV[i] instanceof Automovil){
                a = (Automovil) vecV[i];
                if(a.getDenominacion().compareToIgnoreCase(denominacion) == 0){
                    a.modificar_automovil();
                    a.mostrar_automovil();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No se encontraron Vehiculos con Denominacion: " + denominacion );
        }
    }
    //8) Buscar una bicicleta y permitir modificar sus datos 
    public void buscar_bicicleta(String denominacion){
        Bicicleta b = null;
        boolean encontrado = false;
        int i;
        for(i=0;i<vecV.length;i++){
            if(vecV[i] instanceof Bicicleta){
                b = (Bicicleta) vecV[i];
                if(b.getDenominacion().compareToIgnoreCase(denominacion) == 0){
                    b.modificar_bicicleta();
                    b.mostrar_bicicleta();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No se encontraron Vehiculos con Denominacion: " + denominacion );
        }
    }            
}
