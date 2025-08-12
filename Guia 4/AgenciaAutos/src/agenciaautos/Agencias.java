package agenciaautos;

import javax.swing.JOptionPane;

public class Agencias {
    Vehiculos vAge[];
    public Agencias(){
        int n;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Vehiculos a registrar"));
        }while(n<0);
        vAge = new Vehiculos[n];
        
        for(int i=0;i<vAge.length;i++){
            vAge[i] = null;
        }
        
        for(int i=0;i<vAge.length;i++){
            boolean validar = false;
            while(!validar){
                int op = Integer.parseInt(JOptionPane.showInputDialog("""
                    1- AUTOMOVIL                                  
                    2- MOTOCICLETA
                    Ingrese una opcion a registrar:"""));
                switch(op){
                    case 1: 
                        Automovil a = new Automovil();
                        a.registrar_automovil();
                        a.mostrar_automovil();
                        vAge[i]=a;
                        validar = true;
                        break;
                    case 2:
                        Motocicletas m = new Motocicletas();
                        m.registrar_moto();
                        m.mostrar_moto();
                        vAge[i]=m;
                        validar = true;
                        break;
                    default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta: ");
                }
            }
        }
    }
    // 1) Emitir un listado de automóviles ordenado por precio
    public void listado_automovil(){
        boolean encontrado = false;
        for(int i=0;i<vAge.length -1;i++){
            if(vAge[i] instanceof Automovil){
                for( int j=i+1;j<vAge.length; j++){
                    if(vAge[j] instanceof Automovil){
                        Automovil a1 = (Automovil) vAge[i];
                        Automovil a2 = (Automovil) vAge[j];
                        if(a1.precio_final()> a2.precio_final()){
                            vAge[i] = a2;
                            vAge[j] = a1;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Automovil){
                Automovil a3 = (Automovil) vAge[i];
                a3.mostrar_automovil();
                encontrado = true;
            }        
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Automoviles registrados");}
    }
    // 2) Emitir un listado de motocicletas ordenado por precio
    public void listado_moto(){
        boolean encontrado = false;
        for(int i=0;i<vAge.length -1;i++){
            if(vAge[i] instanceof Motocicletas){
                for(int j=i+1;j<vAge.length;j++){
                    if(vAge[j] instanceof Motocicletas){
                        Motocicletas m1 = (Motocicletas) vAge[i];
                        Motocicletas m2 = (Motocicletas) vAge[j];
                        if(m1.precio_final()>m2.precio_final()){
                            vAge[i] = m2;
                            vAge[j] = m1;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Motocicletas){
                Motocicletas m3 = (Motocicletas) vAge[i];
                m3.mostrar_moto();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Motocicletas registradas");}
    }
    //3) Ingresar una marca y cantidad de puertas. Informar los datos de los automóviles con las características ingresadas.
    public void caracteristica_auto(String marca, int cantidad){
        boolean encontrado = false;
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Automovil){
                Automovil a = (Automovil) vAge[i];
                if(a.getMarca().equalsIgnoreCase(marca) && a.getCant_puertas()== cantidad){
                    a.mostrar_automovil();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Automoviles registrado con la marca: " + marca +", y cantidad de puertas: " + cantidad);}
    }
    //4) Informar los datos de la motocicleta más cara
    public void motocicleta_cara(){
        Motocicletas mCara = null;
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Motocicletas){
                Motocicletas m = (Motocicletas) vAge[i];
                if(mCara == null || m.precio_final()>mCara.precio_final()){
                    mCara = m;
                }
            }
        }
        if(mCara !=null){
            mCara.mostrar_moto();
        }else{JOptionPane.showMessageDialog(null,"No hay Motocicletas registradas");}
    }
    //5) Informar los datos del automóvil más económico
    public void automovil_econ(){
        Automovil eco = null;
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Automovil){
                Automovil a = (Automovil) vAge[i];
                if(eco == null || a.precio_final()<eco.precio_final()){
                    eco = a;
                }
            }
        }
        if(eco!=null){
            eco.mostrar_automovil();
        }else{JOptionPane.showMessageDialog(null,"No hay Automoviles registrados");}
    }
    //6) Emitir un listado de motocicletas ordenado por la cantidad de cilindradas.
    public void listado_moto_cc(){
        boolean encontrado = false;
        for(int i=0;i<vAge.length -1;i++){
            if(vAge[i] instanceof Motocicletas){
                for(int j=i+1;j<vAge.length;j++){
                    if(vAge[j] instanceof Motocicletas){
                        Motocicletas m1 = (Motocicletas) vAge[i];
                        Motocicletas m2 = (Motocicletas) vAge[j];
                        if(m1.getCilindradas()>m2.getCilindradas()){
                            vAge[i] = m2;
                            vAge[j] = m1;
                        }
                    }
                }
            }
        }
        for(int i=0;i<vAge.length;i++){
            if(vAge[i] instanceof Motocicletas){
                Motocicletas m3 = (Motocicletas) vAge[i];
                m3.mostrar_moto();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay motocicletas registradas en el sistema");}
    }
    //7) Ingresar un nombre y apellido y listar los datos del vehículo vendido.
    public void listado_nom_ape(String nom){
        boolean encontrado = false;
        for(int i=0;i<vAge.length;i++){
            if(vAge[i].getPropietario().getNom_ape().equalsIgnoreCase(nom)){
                if(vAge[i] instanceof Automovil){
                    Automovil a = (Automovil) vAge[i];
                    a.mostrar_automovil();
                    encontrado = true;
                }else if(vAge[i] instanceof Motocicletas){
                    Motocicletas m = (Motocicletas) vAge[i];
                    m.mostrar_moto();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Vehiculos a nombre de: " + nom);}
    }
    //8) Ingresar una marca y modelo, y eliminar todos los autos con las características ingresadas
    public void eliminar(String marca, String modelo){
        boolean encontrado = false;
        for(int i=0;i<vAge.length;i++){
            if(vAge[i].getMarca().equalsIgnoreCase(marca) && vAge[i].getModelo().equalsIgnoreCase(modelo)){
                if(vAge[i] instanceof Automovil){
                    Automovil a = (Automovil) vAge[i];
                    a.eliminar_automovil();
                    JOptionPane.showMessageDialog(null,"Automovil eliminado con exito");
                    encontrado = true;
                }else if(vAge[i] instanceof Motocicletas){
                    Motocicletas m = (Motocicletas) vAge[i];
                    m.eliminar_moto();
                    JOptionPane.showMessageDialog(null,"Motocicleta eliminada con exito");
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Vehiculos con Marca: " + marca +", y Modelo: " + modelo);}
    }
}
