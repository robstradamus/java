package proyectocolegio;
// Finalizado a medias
import java.text.ParseException;
import javax.swing.JOptionPane;

public class ProyectoColegio {
    public static Alumno vAlu[];
    public static void main(String[] args) throws ParseException {
        ProyectoColegio p = new ProyectoColegio();
        int n,op;
        do{n= Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de alumnos a registrar: "));
        }while(n<0);
        vAlu = new Alumno[n];
        for(int i=0;i<vAlu.length; i++){
            vAlu[i] = null;
        }
        // Carga de Datos
        for(int i=0; i<vAlu.length;i++){
            Alumno a = new Alumno();
            a.registrar_alumno();
            a.mostrar_alumno();
            vAlu[i] = a;
        }
       
        do{
            op= Integer.parseInt(JOptionPane.showInputDialog("""
                1) Registrar n alumnos
                2) Listado ordenado de alumnos aprobados ( promedio >=6 y asistencia >=70)
                3) Listado ordenado de alumnos desaprobados
                4) Listado de alumnos libres 
                5) Buscar y actualizar un alumno
                6) Buscar y eliminar un alumno
                7) Buscar alumnos por curso y turno
                8) Realizar una matriz de conteo. Cada fila deberá representar un turno y cada columna 
                un curso. Cada componente de la matriz determina la cantidad de alumnos por turno y 
                por curso.
                9) Cantidad de alumnos por turno
                10) Pasar de curso a los alumnos aprobados (promedio y asistencia) para los cursos 1,2,3, 
                4 y 5. En el caso del curso 6, emitir un mensaje “Alumno Egresado”
                11) Buscar alumno por nombre y apellido, si se encuentra mostrar sus datos. Si no se 
                encuentra informar con un mensaje.
                0) Salir                     
                Ingrese una opcion"""));
            switch(op){
                case 1: p.registrar_alumno(); break;
                case 2: p.alumnos_aprobados(); break;
                case 3: p.alumnos_desaprobados(); break;
                case 4: p.alumnos_libres(); break;
                case 5: int legajo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Legajo"));
                        p.buscar_alumno(legajo); break;
                case 6: int leg = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Legajo: "));
                        p.eliminar_alumno(leg); break;
                case 7: String turno = JOptionPane.showInputDialog("Ingrese Turno: ");
                        int curso = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Curso: "));
                        p.busqueda_turnoCurso(turno, curso); break;
                case 8: JOptionPane.showMessageDialog(null,"Falta Desarrollar"); break;
                case 9: p.alumnosXturno(); break;
                case 10: JOptionPane.showMessageDialog(null,"Falta Desarrollar"); break;
                case 11: String nom = JOptionPane.showInputDialog("Ingrese Nombre y Apellido");
                        p.busquedaXnom(nom); break;
                case 0: JOptionPane.showMessageDialog(null, "Saliendo del Programa"); break;
                default: JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");break;
            }        
        }while(op!=0);
    }
    //Registrar n alumnos
    public void registrar_alumno() throws ParseException{
        int n;
        do{n= Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de alumnos a registrar: "));
        }while(n<0);
        if(vAlu == null){
            vAlu = new Alumno[n];
        }
        else{
            Alumno[] newvAlu = new Alumno[vAlu.length +n];
            for(int i=0;i<vAlu.length;i++){
                newvAlu[i] = vAlu[i];
            }
            vAlu = newvAlu;
        }
        for(int i=0; i<vAlu.length;i++){
            Alumno a = new Alumno();
            a.registrar_alumno();
            a.mostrar_alumno();
            vAlu[i] = a;
        }        
    }
    //Listado ordenado de alumnos aprobados ( promedio >=6 y asistencia >=70)
    public void alumnos_aprobados(){
        boolean encontrado = false;
        Alumno aux = null;
        for(int i=0;i<vAlu.length -1;i++){
            for(int j=i+1;j<vAlu.length;j++){
                float promedioI = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
                float promedioJ = (vAlu[j].getNota1() + vAlu[j].getNota2()) / 2.0f; 
                boolean aprobadoI = promedioI >= 6 && vAlu[i].getAsistencia()>=70;
                boolean aprobadoJ = promedioJ >=6 && vAlu[j].getAsistencia()>=70;
                if(aprobadoJ && (promedioJ > promedioI || !aprobadoI)){
                    aux = vAlu[i];
                    vAlu[i] = vAlu[j];
                    vAlu[j] = aux;
                }
             }
        }
        for(int i=0;i<vAlu.length;i++){
            float promedio = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
            if(promedio>=6 && vAlu[i].getAsistencia()>=70){
                JOptionPane.showMessageDialog(null,"Listado de Alumnos Aprobados");
                vAlu[i].mostrar_alumno();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay Alumnos Aprobados");}
    }
    //Listado ordenado de alumnos desaprobados
    public void alumnos_desaprobados(){
        boolean encontrado = false;
        Alumno aux = null;
        for(int i=0;i<vAlu.length -1;i++){
            for(int j=i+1;j<vAlu.length;j++){
                float promedioI = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
                float promedioJ = (vAlu[j].getNota1() + vAlu[j].getNota2()) / 2.0f; 
                boolean aprobadoI = promedioI < 6 && vAlu[i].getAsistencia()<70;
                boolean aprobadoJ = promedioJ < 6 && vAlu[j].getAsistencia()<70;
                if(aprobadoJ && (!aprobadoI || promedioJ < promedioI)){
                    aux = vAlu[i];
                    vAlu[i] = vAlu[j];
                    vAlu[j] = aux;
                }
             }
        }        
        for(int i=0;i<vAlu.length;i++){
            float promedio = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
                if(promedio<6 && vAlu[i].getAsistencia()<70){
                    JOptionPane.showMessageDialog(null,"Listado de Alumnos Desaprobadoss");
                    vAlu[i].mostrar_alumno();
                    encontrado = true;
                }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay alumnos desaprobados");}
    }
    //Listado de alumnos libres 
    public void alumnos_libres(){
        boolean encontrado = false;
        Alumno aux = null;
        for(int i=0;i<vAlu.length -1;i++){
            for(int j=i+1;j<vAlu.length;j++){
                float promedioI = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
                float promedioJ = (vAlu[j].getNota1() + vAlu[j].getNota2()) / 2.0f; 
                boolean aprobadoI = promedioI <4 && vAlu[i].getAsistencia()<40;
                boolean aprobadoJ = promedioJ <4 && vAlu[j].getAsistencia()<40;
                if(aprobadoJ && (!aprobadoI || promedioJ < promedioI)){
                    aux = vAlu[i];
                    vAlu[i] = vAlu[j];
                    vAlu[j] = aux;
                }
             }
        }        
        for(int i=0;i<vAlu.length;i++){
            float promedio = (vAlu[i].getNota1() + vAlu[i].getNota2()) /2.0f;
                if(promedio<4 && vAlu[i].getAsistencia()<40){
                    JOptionPane.showMessageDialog(null,"Listado de Alumnos Libres");
                    vAlu[i].mostrar_alumno();
                    encontrado = true;
                }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No hay alumnos Libres");}        
    }
    //Buscar y actualizar un alumno
    public void buscar_alumno(int legajo) throws ParseException{
        boolean encontrado = false;
        for(int i=0;i<vAlu.length;i++){
            if(vAlu[i].getLegajo() == legajo){
                vAlu[i].modificar_alumno();
                JOptionPane.showMessageDialog(null,"Datos del alumno actualizado");
                vAlu[i].mostrar_alumno();
                encontrado = true;
                break;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null, "No se encontraron Alumno con Legajo: "+ legajo);}
    }
    //Buscar y eliminar un alumno
    public void eliminar_alumno(int legajo){
        boolean encontrado = false;
        for(int i=0;i<vAlu.length;i++){
            if(vAlu[i].getLegajo() == legajo){
                vAlu[i].eliminar_alumno();
                JOptionPane.showMessageDialog(null,"Alumno eliminado correctamente");
                encontrado = true;
                break;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Alumno con Legajo: "+ legajo);}
    }
    //Buscar alumnos por curso y turno
    public void busqueda_turnoCurso(String turno, int curso){
        boolean encontrado = false;
        for(int i=0;i<vAlu.length;i++){
            if(vAlu[i].getTurno().equalsIgnoreCase(turno) && vAlu[i].getCurso() == curso){
                vAlu[i].mostrar_alumno();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null,"No se encontraron Alumnos en Turno: " + turno +" y Curso: " + curso);}
    }
    //Cantidad de alumnos por turno
    public void alumnosXturno(){
        int countM=0;
        int countT=0;
        int countN=0;
        for(int i=0;i<vAlu.length;i++){
            if(vAlu[i].getTurno().equalsIgnoreCase("Mañana")){ countM++; }
            if(vAlu[i].getTurno().equalsIgnoreCase("Tarde")){ countT++;}
            if(vAlu[i].getTurno().equalsIgnoreCase("Noche")){ countN++;}
        }
        JOptionPane.showMessageDialog(null,"Cantidad de Alumnos en Turno Mañana: " + countM);
        JOptionPane.showMessageDialog(null,"Cantidad de Alumnos en Turno Tarde: " + countT);
        JOptionPane.showMessageDialog(null,"Cantidad de Alumnos en Turno Noche: " + countN);
    }
    //Buscar alumno por nombre y apellido, si se encuentra mostrar sus datos. Si no se encuentra informar con un mensaje.
    public void busquedaXnom(String nom){
        boolean encontrado = false;
        for(int i=0;i<vAlu.length;i++){
            if(vAlu[i].getNomyape().equalsIgnoreCase(nom)){
                vAlu[i].mostrar_alumno();
                encontrado = true;
            }
        }
        if(!encontrado){JOptionPane.showMessageDialog(null, "No se encontraron Alumnos con Nombre y Apellido: " + nom);}
    }
}
