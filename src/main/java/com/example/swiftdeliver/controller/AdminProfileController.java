package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class AdminProfileController {

    @FXML
    private ImageView adminImage;

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField phoneField;

    private Admin currentAdmin;

    @FXML
    public void initialize() {
        currentAdmin = Admin.getAdmin();

        String pfpPath = currentAdmin.getProfileImagePath();
        java.util.Properties props = new java.util.Properties();

        try (java.io.FileInputStream in = new java.io.FileInputStream("config.properties")) {
            props.load(in);
            pfpPath = props.getProperty("admin.pfp", pfpPath);
            currentAdmin.setProfileImagePath(pfpPath); // Update the Admin instance with the saved path
        } catch (java.io.IOException e) {
            // if ile doesn't exist, It will use the original default path.
        }

        Image defaultImage;
        if (pfpPath.startsWith("file:") || new File(pfpPath).exists()) {
            defaultImage = new Image(new File(pfpPath).toURI().toString());
        } else {
            defaultImage = new Image(getClass().getResource(pfpPath).toExternalForm());
        }
        adminImage.setImage(defaultImage);
        fullNameField.setText(currentAdmin.getFirstName() + " " + currentAdmin.getLastName());
        usernameField.setText(currentAdmin.getUsername());
        passwordField.setText(currentAdmin.getPassword());
        phoneField.setText(currentAdmin.getPhoneNo());

        adminImage.setOnMouseClicked(e -> changeImage());
    }

    private void changeImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Profile Image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        File selectedFile = fileChooser.showOpenDialog(adminImage.getScene().getWindow());
        if (selectedFile != null) {
            Image newImage = new Image(selectedFile.toURI().toString());
            adminImage.setImage(newImage);

            currentAdmin.setProfileImagePath(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    private void saveProfile(ActionEvent event) {
        if (currentAdmin != null) {

            String[] names = fullNameField.getText().trim().split(" ", 2);
            if (names.length >= 2) {
                currentAdmin.setFirstName(names[0]);
                currentAdmin.setLastName(names[1]);
            } else if (names.length == 1) {
                currentAdmin.setFirstName(names[0]);
            }

            currentAdmin.setUsername(usernameField.getText());
            currentAdmin.setPassword(passwordField.getText());
            currentAdmin.setPhoneNo(phoneField.getText());

            java.util.Properties props = new java.util.Properties();
            props.setProperty("admin.pfp", currentAdmin.getProfileImagePath());

            try (java.io.FileOutputStream out = new java.io.FileOutputStream("config.properties")) {
                props.store(out, "Admin Configurations");
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Profile Updated");
            alert.setHeaderText(null);
            alert.setContentText("Admin profile updated successfully!");
            alert.showAndWait();
        }
    }
}
