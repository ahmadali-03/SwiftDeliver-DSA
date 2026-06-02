package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.database.UserDatabase;
import com.example.swiftdeliver.utils.AccessUser;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class UserLoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField userPasswordField;


    public void userLogin() {

        String username = usernameField.getText();
        String password = String.valueOf(userPasswordField.getText());

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Fill all fields!!");
            return;
        }

        User user = UserDatabase.users.searchUser(username, password);

        if (user == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Username or password is incorrect!");
            alert.showAndWait();
            return;
        }

        System.out.println(user);
        AccessUser.setUser(user);

        SceneHandler.changeScene("user-dashboard.fxml", "Dashboard", true);



    }

    @FXML
    void goBack(javafx.event.ActionEvent event) throws IOException {
        SceneHandler.changeScene( "authentication-selection.fxml", "Authentication Selection", false);
    }
}