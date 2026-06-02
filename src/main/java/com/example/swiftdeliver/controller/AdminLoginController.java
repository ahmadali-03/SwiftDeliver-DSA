package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.Admin;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

import java.io.IOException;

public class AdminLoginController {

    @FXML
    private TextField adminUsernameField;

    @FXML
    private PasswordField adminPasswordField;

    @FXML
    public void adminLogin(ActionEvent event) throws IOException {
        String username = adminUsernameField.getText();
        String password = adminPasswordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Fill all fields!");
            alert.show();
            return;
        }

        Admin admin = Admin.getAdmin();
        if (username.equals(admin.getUsername()) && password.equals(admin.getPassword())) {
            SceneHandler.changeScene("admin-dashboard.fxml", "Admin Dashboard", true);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Username or Password incorrect!");
            alert.show();
        }
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        SceneHandler.changeScene("home.fxml", "Swift Deliver", false);
    }
}
