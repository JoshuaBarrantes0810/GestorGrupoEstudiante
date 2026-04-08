/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author andre_3e6xvb2
 */
public class Student {
    private int studentID;
    private String studentName;
    private String studentLevel;
    private Group group;
   
    public Student(int ID, String name, String level, Group group){
        this.studentID = ID;
        this.studentName = name;
        this.studentLevel = level;
        this.group = group;
    }
   
    public int getStudentID(){
        return this.studentID;
    }
    public String getstudentName(){
        return this.studentName;
    }
    public String getstudentLevel(){
        return this.studentLevel;
    }
    public Group getstudentGroup(){
        return this.group;
    }
    @Override
    public String toString(){
        return "ID: "+ studentID + " | " + "Nombre: " +studentName+" | "+ "Nivel: "+studentLevel+" | "+"Grupo: "+group.getcode();
    }
}
