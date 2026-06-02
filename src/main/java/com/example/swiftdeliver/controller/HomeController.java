package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.utils.SceneHandler;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {
    @FXML
    private Label welcomeText;

    Stage stage;
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private void switchToAuthenticationSelection(ActionEvent event) throws IOException {
        SceneHandler.changeScene( "authentication-selection.fxml", "Authentication Selection", false);
    }

    @FXML
    private void switchToAdminLogin(javafx.event.ActionEvent event) throws IOException {
        SceneHandler.changeScene( "admin-login.fxml", "Admin Login", false);
    }

    @FXML
    private void exitApp(javafx.event.ActionEvent event) {
        System.exit(0);
    }

}