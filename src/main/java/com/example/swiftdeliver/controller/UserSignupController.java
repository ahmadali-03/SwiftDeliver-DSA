package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.Address;
import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.database.UserDatabase;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class UserSignupController {
    @FXML
    private Label welcomeText;

    Stage stage;
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }


    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField usernameField;
    @FXML private PasswordField userPasswordField;
    @FXML private TextField phoneNoField;
    @FXML private TextField houseNoField;
    @FXML private TextField countryField;
    @FXML private TextField cityField;
    @FXML private TextField streetField;


    public void signup() throws IOException {

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = userPasswordField.getText().trim();
        String phoneNo = phoneNoField.getText().trim();

        String country = countryField.getText().trim();
        String city = cityField.getText().trim();
        String street = streetField.getText().trim();
        String houseNoText = houseNoField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty()
                || phoneNo.isEmpty() || country.isEmpty() || city.isEmpty() || street.isEmpty() || houseNoText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please fill all fields!", ButtonType.OK);
            alert.show();
            return;
        }

        int houseNo;
        try {
            houseNo = Integer.parseInt(houseNoText);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "House Number must be a valid number!", ButtonType.OK);
            alert.show();
            return;
        }

        if (!phoneNo.matches("\\d+")) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Phone Number must contain digits only!", ButtonType.OK);
            alert.show();
            return;
        }

        Address tempAddress = new Address(houseNo, street, city, country);
        User user = new User(firstName, lastName, username, password, phoneNo, tempAddress);

        UserDatabase.users.addUser(user);
        UserDatabase.saveUsers();

        SceneHandler.changeScene("authentication-selection.fxml", "Authentication Selection", false);
    }

    @FXML
    private void goBack(javafx.event.ActionEvent event) throws IOException {
        SceneHandler.changeScene("authentication-selection.fxml", "Authentication Selection", false);
    }

}