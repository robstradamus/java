package restaurante;    

import javax.swing.JOptionPane;

public class Carta {
    Alimento vAlimento[];
    Carta(){
        int n;
        do{n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de alimento a registrar: "));
        }while(n<0);
        vAlimento = new Alimento[n];
        for(int i=0;i<vAlimento.length;i++){
            vAlimento[i]=null;
        }
        for(int i = 0;i<vAlimento.length;i++){
            int op = Integer.parseInt(JOptionPane.showInputDialog("""
                        1- Registrar Postre
                        2- Registrar Plato Principal                                                            
                        Ingrese una opcion: """));
            switch(op){
                case 1: 
                    Postre p = new Postre();
                    p.registrar();
                    p.mostrar();
                    vAlimento[i] = p;
                    break;
                case 2:
                    Plato_Principal p1 = new Plato_Principal();
                    p1.registrar();
                    p1.mostrar();
                    vAlimento[i] = p1;
                    break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
        }
    }
    //1) Emitir un listado de los platos principales, ordenados en forma decreciente por el tiempo de demora. 
    public void forma_decreciente(){
        Plato_Principal plato1, plato2 = null;
        boolean encontrado = false;
        
        for(int i=0; i<vAlimento.length -1 -i;i++){
            for(int j=0;i<vAlimento.length -1-i;i++){
                if (vAlimento[j] instanceof Plato_Principal && vAlimento[j + 1] instanceof Plato_Principal) {
                    plato1 = (Plato_Principal) vAlimento[j];
                    plato2 = (Plato_Principal) vAlimento[j + 1];
                    if (plato1.getDemora() < plato2.getDemora()) {
                        vAlimento[j] = plato2;
                        vAlimento[j + 1] = plato1;
                        encontrado = true;
                        vAlimento[j].mostrar();
                    }
                }                
            }
        }     
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No se encontraron Platos");
        }
    }
    //2) Ingresar un tipo de pasta, e informar todos los datos del plato principal 
    public void pasta(String pasta){
        Plato_Principal plato;
        boolean encontrado = false;
        for(int i=0;i<vAlimento.length;i++){
            if(vAlimento[i] instanceof Plato_Principal){
                plato = (Plato_Principal) vAlimento[i];
                
                if(plato.getTipo_pasta().equalsIgnoreCase(pasta)){
                    encontrado = true;
                    plato.mostrar();
                }
            }
        }
        if(!encontrado){
            JOptionPane.showMessageDialog(null,"No se encontraron el tipo de pasta: " + pasta);
        }
    }
    //3) Buscar los datos de los postres, a partir del tipo de postre ingresado por teclado. 
    public void postre(String postre){
        boolean encontrado = false;
        for(int i=0;i<vAlimento.length;i++){
            if(vAlimento[i] instanceof Postre){
                Postre p = (Postre) vAlimento[i];
                if(p.getTipo_postre().equalsIgnoreCase(postre)){
                    p.mostrar();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay datos del Tipo de Postre: " + postre);}
    }
    //4) Buscar un plato y permitir modificar sus datos
    public void modificar_plato(String plato){
        boolean encontrado = false;
        for(int i=0;i<vAlimento.length;i++){
            if(vAlimento[i] instanceof Plato_Principal){
                Plato_Principal p = (Plato_Principal) vAlimento[i];
                if(p.getNombre().equalsIgnoreCase(plato)){
                    p.modificar();
                    encontrado = true;
                }
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontró el Plato: " + plato);}
    }
}
