/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorModelo;

import Modelo.Group;
import Modelo.Professor;
import Modelo.Student;
import java.util.HashMap;
import java.util.HashSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author andre_3e6xvb2
 */
public class Gestor {
    private ObservableList<Student> studentList = FXCollections.observableArrayList();
    private ObservableList<Professor> professorList = FXCollections.observableArrayList();
    private ObservableList<Group> groupsList = FXCollections.observableArrayList();
    private HashMap<String,Group> groupMap = new HashMap<>();
    private HashSet<Integer> studentIds = new HashSet<>();
    private HashMap<Integer,Professor> professorIds = new HashMap<>();
    
    public void createGroup(String code, String level, int professorId){
        Professor prof = searchProfessor(professorId);
        if(prof == null){
            throw new IllegalArgumentException("Error: No existe un profesor con ese ID");
        }
        if(groupMap.containsKey(code)){
            throw new IllegalArgumentException("Error: No existe un grupo con ese ID");   
        }
        Group newGroup = new Group(code,level,prof);
        groupMap.put(code, newGroup);
        groupsList.add(newGroup);
    }
    
    public Group searchGroup(String code){
        return groupMap.get(code);
    }
    
    public Professor searchProfessor(int id){
        return professorIds.get(id);
    }
    
    public void createProfessor(int id, String name){
        if(id < 100000000 || id > 999999999){
            throw new IllegalArgumentException("ID fuera de los limites");
        }
        if(professorIds.containsKey(id)){
            throw new IllegalArgumentException("Ya existe un profesor con ese ID");
        }
        Professor prof = new Professor(id,name);
        professorIds.put(id, prof);
        professorList.add(prof);
    }
    
    public void createStudent(int id, String name, String level, Group group){
        if(id < 100000000 || id > 999999999){
            throw new IllegalArgumentException("ID fuera de los limites");
        }
        if(studentIds.contains(id)){
            throw new IllegalArgumentException("Ya existe un estudiante con ese ID");
        }
        Student student = new Student(id,name,level,group);
        studentIds.add(id);
        studentList.add(student);
    }
    
    public ObservableList<Student>getStudentList(){
        return this.studentList;
    }
    public ObservableList<Professor>getProfessorList(){
        return this.professorList;
    }
    public ObservableList<Group>getGroupList(){
        return this.groupsList;
    }
}
