package tiendaelectronica;

import javax.swing.JOptionPane;

public class Cargador {
    private String tipo;
    private int potencia;

    public Cargador(String tipo, int potencia) {
        this.tipo = tipo;
        this.potencia = potencia;
    }
    public Cargador(){
        this.tipo = "";
        this.potencia = 0;        
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getPotencia() {
        return potencia;
    }
    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
    
    public void registrar_tipo(){
        boolean validar = false;
        boolean validarW = false;
        int op;
        while(!validar){
            tipo = JOptionPane.showInputDialog("Ingrse un tipo de cargador: RAPIDO/ESTANDAR");
            if(tipo.equalsIgnoreCase("Rapido")){
                tipo = "Rapido";
                validar = true;
            }
            else if(tipo.equalsIgnoreCase("estandar")){
                tipo = "Estandar";
                validar = true;
            }
            else{JOptionPane.showMessageDialog(null,"Ingrese un tipo de cargador valido");}
        }
        while(!validarW){
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                1- 5W
                2- 10W                                                
                3- 15W                                                
                4- 25W                                                
                5- 45W                                                
                6- 100W
                Ingrese una opcion para elegir Potencia(W): """));
            switch(op){
                case 1: potencia = 5; validarW = true; break;
                case 2: potencia = 10; validarW = true; break;
                case 3: potencia = 15; validarW = true; break;
                case 4: potencia = 25; validarW = true; break;
                case 5: potencia = 45; validarW = true; break;
                case 6: potencia = 100; validarW = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion correcta");
                    break;
            }
        }
    }
    public void mostrar_cargador(){
        JOptionPane.showMessageDialog(null,"*** DATOS DEL CARGADOR ***"
        +"\n TIPO: " + getTipo()
        +"\n POTENCIA: " + getPotencia());
    }
    
}
