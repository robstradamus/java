package proyectocolegio;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Alumno {
    private static int idLegajo = 100;
    private int legajo;
    private String nomyape;
    private Date fInscripcion;
    private int nota1;
    private int nota2;
    private int asistencia;
    private String turno;
    private int curso;

    public Alumno(int legajo, String nomyape, Date fInscripcion, int nota1, int nota2, int asistencia, String turno, int curso) {
        this.legajo = idLegajo ++;
        this.nomyape = nomyape;
        this.fInscripcion = fInscripcion;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.asistencia = asistencia;
        this.turno = turno;
        this.curso = curso;
    }
    public Alumno(){
        this.legajo = 0;
        this.nomyape = "";
        this.fInscripcion = null;
        this.nota1 = 0;
        this.nota2 = 0;
        this.asistencia = 0;
        this.turno = "";
        this.curso = 0;    
    }
    public static int getIdLegajo() {        return idLegajo;    }
    public static void setIdLegajo(int aIdLegajo) {        idLegajo = aIdLegajo;    }
    public int getLegajo() {        return legajo;    }
    public void setLegajo(int legajo) {        this.legajo = legajo;    }
    public String getNomyape() {        return nomyape;    }
    public void setNomyape(String nomyape) {        this.nomyape = nomyape;    }
    public Date getfInscripcion() {        return fInscripcion;    }
    public void setfInscripcion(Date fInscripcion) {        this.fInscripcion = fInscripcion;    }
    public int getNota1() {        return nota1;    }
    public void setNota1(int nota1) {        this.nota1 = nota1;    }
    public int getNota2() {        return nota2;    }
    public void setNota2(int nota2) {        this.nota2 = nota2;    }
    public int getAsistencia() {        return asistencia;    }
    public void setAsistencia(int asistencia) {        this.asistencia = asistencia;    }
    public String getTurno() {        return turno;    }
    public void setTurno(String turno) {        this.turno = turno;    }
    public int getCurso() {        return curso;}
    public void setCurso(int curso) {        this.curso = curso;    }
    
    public void registrar_alumno() throws ParseException{
        boolean validar = false;
        boolean validarC = false;
        int op,op1;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        int leg = idLegajo ++;
        setLegajo(leg);
        nomyape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido: ");
        fInscripcion = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Inscripcion: "));
        do{nota1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 1: "));
        }while(nota1<0);
        do{nota2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 2: "));
        }while(nota2<0);
        do{asistencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese asistencia: "));
        }while(asistencia<0);
        while(!validar){
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                    1- MAÑANA
                    2- TARDE
                    3- NOCHE  
                    Seleccione Turno: """));
            switch(op){
                case 1: turno = "Mañana"; validar = true; break;
                case 2: turno = "Tarde"; validar = true; break;
                case 3: turno = "Noche"; validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
        }
        // Validacion para Ingresar el curso correcto
        while(!validarC){
            op1 = Integer.parseInt(JOptionPane.showInputDialog("""
                Curso -->    (1) 
                Curso -->    (2)
                Curso -->    (3)
                Curso -->    (4)
                Curso -->    (5)
                Curso -->    (6)
                Seleccione un Curso: """));
            switch(op1){
                case  1: curso = 1; validarC = true; break;
                case  2: curso = 2; validarC = true; break;
                case  3: curso = 3; validarC = true; break;
                case  4: curso = 4; validarC = true; break;
                case  5: curso = 5; validarC = true; break;
                case  6: curso = 6; validarC = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese un curso valido"); break;
            }
        }
    }
    
    public void mostrar_alumno(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        String fInc = formato.format(fInscripcion);
        JOptionPane.showMessageDialog(null,"***DATOS DEL ALUMNO***"
                                    + "\n LEGAJO: " + getLegajo()
                                    + "\n NOMBRE Y APELLIDO: " + getNomyape()
                                    + "\n FECHA DE INSCRIPCION: " + fInc
                                    + "\n NOTA 1: " + getNota1()
                                    + "\n NOTA 2: " + getNota2()
                                    + "\n ASISTENCIA: " + getAsistencia()
                                    + "\n TURNO: " + getTurno()
                                    + "\n CURSO: " + getCurso());
      
    }
    public void modificar_alumno() throws ParseException{
        boolean validarC = false;
        boolean validar = false;
        int op,op1;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        nomyape = JOptionPane.showInputDialog("Ingrese Nombre y Apellido: ");
        fInscripcion = formato.parse(JOptionPane.showInputDialog("Ingrese Fecha de Inscripcion: "));
        do{nota1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 1: "));
        }while(nota1<0);
        do{nota2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 2: "));
        }while(nota2<0);
        do{asistencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese asistencia: "));
        }while(asistencia<0);
        while(!validar){
            op = Integer.parseInt(JOptionPane.showInputDialog("""
                    1- MAÑANA
                    2- TARDE
                    3- NOCHE  
                    Seleccione Turno: """));
            switch(op){
                case 1: turno = "Mañana"; validar = true; break;
                case 2: turno = "Tarde"; validar = true; break;
                case 3: turno = "Noche"; validar = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese una opcion valida"); break;
            }
        }
        // Validacion para Ingresar el curso correcto
        while(!validarC){
            op1 = Integer.parseInt(JOptionPane.showInputDialog("""
                Curso -->    (1) 
                Curso -->    (2)
                Curso -->    (3)
                Curso -->    (4)
                Curso -->    (5)
                Curso -->    (6)
                Seleccione un Curso: """));
            switch(op1){
                case  1: curso = 1; validarC = true; break;
                case  2: curso = 2; validarC = true; break;
                case  3: curso = 3; validarC = true; break;
                case  4: curso = 4; validarC = true; break;
                case  5: curso = 5; validarC = true; break;
                case  6: curso = 6; validarC = true; break;
                default: JOptionPane.showMessageDialog(null,"Ingrese un curso valido"); break;
            }
        }        
    }
    public void eliminar_alumno(){
        this.setLegajo(0);
        this.setNomyape("");
        this.setNota1(0);
        this.setNota2(0);
        this.setAsistencia(0);
        this.setTurno("");
        this.setCurso(0);
        this.setfInscripcion(null);
    }
}
