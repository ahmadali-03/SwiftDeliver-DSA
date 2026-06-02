package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.utils.SceneHandler;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class AuthenticationSelection {

    @FXML
    private void switchToUserSignup(javafx.event.ActionEvent event) throws IOException {
        SceneHandler.changeScene("user-signup.fxml", "User Signup", false);
    }

    @FXML
    private void switchToUserLogin(ActionEvent event) throws IOException {
        SceneHandler.changeScene("user-login.fxml", "User Login", false);
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        SceneHandler.changeScene("home.fxml", "Swift Deliver", false);
    }

}