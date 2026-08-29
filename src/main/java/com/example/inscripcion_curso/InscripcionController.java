package com.example.inscripcion_curso;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InscripcionController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
