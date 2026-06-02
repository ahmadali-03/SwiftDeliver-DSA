package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.OrderManager;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.net.URL;

public class AdminDashboardController {

    @FXML
    private AnchorPane contentPane;

    @FXML
    public void initialize() {
        loadView("/com/example/swiftdeliver/admin-profile.fxml");
        URL resource = getClass().getResource("/com/example/swiftdeliver/admin-profile.fxml");
        System.out.println(resource);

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
    private void viewProfile() {
        loadView("/com/example/swiftdeliver/admin-profile.fxml");
    }

    @FXML
    private void viewUsers() {
        loadView("/com/example/swiftdeliver/user-table-adminDashboard.fxml");
    }

    @FXML
    private void manageOrders(ActionEvent event) {
        loadView("/com/example/swiftdeliver/manage-orders.fxml");
    }

    @FXML
    private void manageRoutes() {

        loadView("/com/example/swiftdeliver/manage-routes.fxml");
    }

    @FXML
    private void logout() {
        SceneHandler.changeScene("home.fxml", "SwiftDeliver", false);
    }
}