
package Modelo;

public class Professor {
    
    private String professorName;
    private int professorID;
    
    public Professor (int professorID,String professorName){
        this.professorID = professorID;
        this.professorName = professorName; 
    }
    public int getprofesorID(){
        return this.professorID;
    }
    public String getprofessorName(){
        return this.professorName;
    }
    @Override
    public String toString(){
        return "ID: " + professorID +  " | " + "Nombre: " + professorName;
    }
}
