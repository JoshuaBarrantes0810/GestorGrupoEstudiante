
package Modelo;


public class Group {
    private String code;
    private String  level;
    private Professor professor;
    
    public Group(String code, String level, Professor professor){
        this.code = code;
        this.level = level;
        this.professor = professor;
    }
    
    public String getcode(){
        return this.code;
    }
    public String getlevel(){
        return this.level;
    }
    public Professor getprofessor(){
        return this.professor;
    }
    @Override
    public String toString(){
        return "Codigo: "+code+" | "+"Nivel: "+level+" | "+professor.getprofessorName();
    }
}
