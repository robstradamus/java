package final1;

import java.text.ParseException;
import javax.swing.JOptionPane;

public class GestionProyectos {
    Proyecto vPro[];
    
    public GestionProyectos() throws ParseException{
        int n;
        do{ n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de Proyectos a Registrar"));
        }while(n<0);
        vPro = new Proyecto[n];
        
        for(int i=0; i<vPro.length;i++){
            vPro[i]= null;
        }
        for(int i=0; i<vPro.length;i++){
            Proyecto p = new Proyecto();
            p.registrar_proyecto();
            p.mostrar_proyecto();
            vPro[i] =p;
        }
    }
}
