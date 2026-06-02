package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.*;
import com.example.swiftdeliver.utils.AccessUser;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;

public class UserProfileController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField balanceField;

    private User currentUser;

    @FXML
    public void initialize() {
        currentUser = AccessUser.getUser();

        if (currentUser != null) {
            firstNameField.setText(currentUser.getFirstName());
            lastNameField.setText(currentUser.getLastName());
            usernameField.setText(currentUser.getUsername());
            phoneField.setText(currentUser.getPhoneNo());
            passwordField.setText(currentUser.getPassword());
            balanceField.setText(String.valueOf(currentUser.getBalance()));
        }
    }

    @FXML
    private void saveProfile(ActionEvent event) throws IOException {
        currentUser.setFirstName(firstNameField.getText());
        currentUser.setLastName(lastNameField.getText());
        currentUser.setUsername(usernameField.getText());
        currentUser.setPassword(passwordField.getText());
        AccessUser.updateUser(currentUser);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Profile Updated");
        alert.setHeaderText(null);
        alert.setContentText("User profile updated successfully!");
        alert.showAndWait();
    }

    @FXML
    private void updateBalance(ActionEvent event) {
        try {
            double newBalance = Double.parseDouble(balanceField.getText());
            currentUser.setBalance(newBalance);
            AccessUser.updateUser(currentUser);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Balance Updated");
            alert.setHeaderText(null);
            alert.setContentText("Balance updated successfully!");
            alert.showAndWait();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid number for balance.");
            alert.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}