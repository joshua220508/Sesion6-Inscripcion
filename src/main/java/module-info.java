module com.example.inscripcion_curso {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.inscripcion_curso to javafx.fxml;
    exports com.example.inscripcion_curso;
}