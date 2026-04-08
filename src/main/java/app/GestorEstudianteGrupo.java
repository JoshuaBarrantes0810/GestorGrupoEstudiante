
package app;

import GestorModelo.Gestor;
import Modelo.Group;
import Modelo.Professor;
import Modelo.Student;


import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class GestorEstudianteGrupo extends Application {
    private Gestor gestor = new Gestor();
    
    private TextField groupCode = new TextField();
    private TextField groupLevel = new TextField();
    private TextField profesorId = new TextField();
    private TextField prfId = new TextField();
    private TextField prfName = new TextField();
    private TextField studentId = new TextField();
    private TextField studentName = new TextField();
    private TextField studentLevel = new TextField();
    private TextField studentGroup = new TextField();
    
    private Button addGroupButton = new Button("Agregar grupo");
    private Button addStudentButton = new Button("Agregar estudiante");
    private Button addProfesorButton = new Button("Agregar profesor");
    
    private Label duplicateGroup = new Label("Ya existe un grupo con dicho código, por favor ingrese uno diferente.");
    private Label duplicateStudent = new Label("Ya existe un estudiante con dicho ID, por favor ingrese uno diferente");
    private Label notExistingGroup = new Label("No existe un grupo con ese código.");
    private Label notExistingPrf = new Label("No existe un profesor con ese ID.");
    private Label emptySpace = new Label("Todos los campos deben ser llenados.");
    private Label emptySpaceStd = new Label("Todos los campos deben ser llenados.");
    private Label emptyGrp = new Label("Todos los campos deben ser llenados.");
    private Label duplicatePrf = new Label("Ya existe un profesor con dicho ID, por favor ingrese uno diferente");
    
    //Crea listas visibles para Profesor, Grupo y Estudiante
    private VBox table(){
        ListView<Professor> profesorList = new ListView<>();
        profesorList.setItems(gestor.getProfessorList());
        ListView<Group> groupList = new ListView<>();
        groupList.setItems(gestor.getGroupList());
        ListView<Student> studentList = new ListView<>();
        studentList.setItems(gestor.getStudentList());
        return new VBox(10,new Label("Profesores"),profesorList,new Label("Grupos"),groupList,new Label("Estudiantes"),studentList);
    }
    //Crea un GridPane con espacio necesario para cada grupo de TextField
    private GridPane createGrids(){
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(5);
        return grid;
    }
    //Función auxiliar para los TextField de los profesores
    private GridPane addProfesorsFields(){
        GridPane grid = createGrids();
        duplicatePrf.setVisible(false);
        emptySpace.setVisible(false);
        prfId.setPromptText("Ej: 600000002");
        prfName.setPromptText("Ej: Eddy Ramírez ");
        grid.add(new Label("ID Profesor:"), 0, 0);
        grid.add(prfId, 1, 0);
        grid.add(duplicatePrf, 1, 1);
        grid.add(new Label("Nombre profesor:"), 0, 2);
        grid.add(prfName, 1, 2);
        grid.add(emptySpace, 1, 3);
        grid.add(addProfesorButton, 1, 4);
        prfId.setTextFormatter(new TextFormatter<>(change ->{
            if(change.getText().matches("[0-9]*"))return change;
            return null;
        }));
        return grid;
    }
    //Función auxiliar para los TextField de los grupos
    private GridPane addGroupsFields(){
        GridPane grid = createGrids();
        duplicateGroup.setVisible(false);
        emptyGrp.setVisible(false);
        notExistingPrf.setVisible(false);
        groupCode.setPromptText("Ej: OCC200");
        groupLevel.setPromptText("Ej: Segundo nivel");
        profesorId.setPromptText("Ej: 600000002");
        grid.add(new Label("Código:"), 0, 0);
        grid.add(groupCode, 1, 0);
        grid.add(duplicateGroup, 1, 1);
        grid.add(new Label("Nivel:"), 0, 2);
        grid.add(groupLevel, 1, 2);
        grid.add(new Label("ID Profesor:"), 0, 3);
        grid.add(profesorId, 1, 3);
        grid.add(notExistingPrf, 1, 4);
        grid.add(emptyGrp, 1, 5);
        grid.add(addGroupButton, 1, 6);
        profesorId.setTextFormatter(new TextFormatter<>(change ->{
            if(change.getText().matches("[0-9]*"))return change;
            return null;
        }));
        return grid;
    }
    //Función auxiliar para los TextField de los estudiantes
    private GridPane addStudentsFields(){
        GridPane grid = createGrids();
        emptySpaceStd.setVisible(false);
        duplicateStudent.setVisible(false);
        notExistingGroup.setVisible(false);
        studentId.setPromptText("Ej: 600000001");
        studentName.setPromptText("Ej: Joshua");
        studentLevel.setPromptText("Ej: Segundo nivel");
        studentGroup.setPromptText("Ej: OCC200");
        grid.add(new Label("ID estudiante:"), 0, 0);
        grid.add(studentId, 1, 0);
        grid.add(new Label("Nombre:"), 0, 1);
        grid.add(studentName, 1, 1);
        grid.add(new Label("Nivel:"), 0, 2);
        grid.add(studentLevel, 1, 2);
        grid.add(new Label("Grupo:"), 0, 3);
        grid.add(studentGroup, 1, 3);
        grid.add(notExistingGroup, 1, 5);
        grid.add(duplicateStudent, 1, 6);
        grid.add(emptySpaceStd, 1, 7);
        grid.add(addStudentButton, 1, 8);
        //Evita que el usuario ingrese valores no numéricos al campo del ID.
        studentId.setTextFormatter(new TextFormatter<>(change -> {
          if(change.getText().matches("[0-9]*")) return change;
          return null;
        }));
        return grid;
    }
    //Función auxiliar para manejar la creación de profesores mediante el controlador
    private void handleProfesors() {
        String name = prfName.getText().trim();
        if(prfId.getText().isEmpty() || name.isEmpty()){
            emptySpace.setVisible(true);
            return;
        }
        emptySpace.setVisible(false);
        int id = Integer.parseInt(prfId.getText());
        try{
            gestor.createProfessor(id, name);
            duplicatePrf.setVisible(false);
        }catch(IllegalArgumentException e){
            duplicatePrf.setText(e.getMessage());
            duplicatePrf.setVisible(true);
        } 
        prfId.clear();
        prfName.clear();
    }
    //Función auxiliar para manejar la creación de grupos mediante el controlador
    private void handleGroups(){
        String code = groupCode.getText().trim();
        String level = groupLevel.getText().trim();
        if(code.isEmpty() || level.isEmpty() || profesorId.getText().isEmpty()){
            emptyGrp.setVisible(true); 
            return;
        }
        emptyGrp.setVisible(false);
        int id = Integer.parseInt(profesorId.getText());
        Professor prf = gestor.searchProfessor(id);
        if(prf==null){
            notExistingPrf.setVisible(true);
            return;
        }
        notExistingPrf.setVisible(false);
        try{
            gestor.createGroup(code, level, id);
            duplicateGroup.setVisible(false);
        }catch(IllegalArgumentException e){
            duplicateGroup.setVisible(true);
        }
        groupCode.clear();
        groupLevel.clear();
        profesorId.clear();
    }
    //Función auxiliar para manejar la creación de estudiantes mediante el controlador
    private void handleStudents(){
        String name = studentName.getText().trim(); 
        String level = studentLevel.getText().trim(); 
        String stdGroup = studentGroup.getText().trim();
        if(studentId.getText().isEmpty() || name.isEmpty() || level.isEmpty() || stdGroup.isEmpty()){
            emptySpaceStd.setVisible(true);
            return;
        }
        emptySpaceStd.setVisible(false);
        int id = Integer.parseInt(studentId.getText());
        Group grp = gestor.searchGroup(stdGroup);
        if(grp==null){notExistingGroup.setVisible(true);return;}
        notExistingGroup.setVisible(false);
        try{
            gestor.createStudent(id, name, level, grp);
            duplicateStudent.setVisible(false);
        }catch(IllegalArgumentException e){
            duplicateStudent.setText(e.getMessage());
            duplicateStudent.setVisible(true);
        }
        studentName.clear();
        studentId.clear();
        studentLevel.clear();
        studentGroup.clear();
    }
    //Función auxiliar que agrega un estilo a los label de errores
    private void setStyleErrors(){
        duplicatePrf.getStyleClass().add("error");
        duplicateGroup.getStyleClass().add("error");
        duplicateStudent.getStyleClass().add("error");
        notExistingGroup.getStyleClass().add("error");
        notExistingPrf.getStyleClass().add("error");
        emptySpace.getStyleClass().add("error");
        emptySpaceStd.getStyleClass().add("error");
        emptyGrp.getStyleClass().add("error");
    }
    
    @Override
    public void start(Stage stage) throws Exception {
        Label title = new Label("Gestor Estudiantes y Grupos");
        title.getStyleClass().add("Titulo");
        setStyleErrors();       
        VBox leftSide = new VBox(10,title,addProfesorsFields(),new Separator(), addGroupsFields(),new Separator(),addStudentsFields());
        leftSide.setPadding(new Insets(20));
        VBox rightSide = table();
        rightSide.setPadding(new Insets(20));
        HBox window = new HBox(30,leftSide,rightSide);      
        addGroupButton.setOnAction(e -> {handleGroups();});
        addStudentButton.setOnAction(e ->{handleStudents();});    
        addProfesorButton.setOnAction(e ->{handleProfesors();});
        Scene scene = new Scene(window, 1000, 600);
        scene.getStylesheets().add(getClass().getResource("/Recurso/Estilos.css").toExternalForm());
        stage.setTitle("Gestor Estudiantes y Grupos");
        stage.setScene(scene);
        stage.show();
    }
}
