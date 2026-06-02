package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.utils.AccessUser;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class UserDashboardController {
    @FXML
    private Label greetLabel;

    @FXML
    private AnchorPane contentPane;

    @FXML
    private void initialize() {
        User user = AccessUser.getUser();
        greetLabel.setText("Welcome " + user.getFirstName() + " " + user.getLastName());
        loadView("/com/example/swiftdeliver/user-profile.fxml");
    }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent pane = loader.load();
            contentPane.getChildren().clear();
            contentPane.getChildren().add(pane);
            AnchorPane.setTopAnchor(pane, 0.0);
            AnchorPane.setBottomAnchor(pane, 0.0);
            AnchorPane.setLeftAnchor(pane, 0.0);
            AnchorPane.setRightAnchor(pane, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goToProfile() {
        loadView("/com/example/swiftdeliver/user-profile.fxml");
    }

    @FXML
    private void goToAddDelivery() {
        loadView("/com/example/swiftdeliver/add-delivery.fxml");
    }

    @FXML
    private void goToHistory() {
        loadView("/com/example/swiftdeliver/user-history.fxml");
    }

    @FXML
    private void logout() {
        SceneHandler.changeScene("authentication-selection.fxml", "Swift Deliver", false);
    }

}