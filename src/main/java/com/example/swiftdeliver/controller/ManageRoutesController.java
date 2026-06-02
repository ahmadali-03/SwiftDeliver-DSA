package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.RouteManager;
import com.example.swiftdeliver.database.GraphHandler;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;
import java.util.List;

public class ManageRoutesController {

    @FXML
    public void initialize() {
        try {
            routeManager = RouteManager.getInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        updateComboBoxes();
    }

    public ManageRoutesController() {
    }

    private RouteManager routeManager = RouteManager.getInstance();

    @FXML
    private TextField txtNodeName;

    @FXML
    private ComboBox<String> comboFromNode;

    @FXML
    private ComboBox<String> comboDeleteNode;

    @FXML
    private ComboBox<String> comboToNode;

    @FXML
    private TextField txtEdgeWeight;

    @FXML
    private Label lblStatus;

    @FXML
    private void addNode() throws IOException {
        String node = txtNodeName.getText().trim();

        if (node.isEmpty()) {
            showError("Node name cannot be empty.");
            return;
        }

        if (routeManager.hasNode(node)) {
            showError("Node already exists.");
            return;
        }

        routeManager.addNode(node);
        showInfo("Node '" + node + "' added successfully!");

        updateComboBoxes();
        GraphHandler.saveGraph(routeManager.getGraph());
        txtNodeName.clear();
    }

    @FXML
    private void addEdge() throws IOException {
        String from = comboFromNode.getValue();
        String to = comboToNode.getValue();
        String weightStr = txtEdgeWeight.getText().trim();

        if (routeManager.isEmpty()) {
            showError("Graph is empty. Create a graph first.");
            return;
        }
        if (from == null) {
            showError("Please select the start node.");
            return;
        }

        if (to == null) {
            showError("Please select the end node.");
            return;
        }
        if (from.equals(to)) {
            showError("Start and end nodes cannot be the same.");
            return;
        }
        if (weightStr.isEmpty()) {
            showError("Please enter edge weight.");
            return;
        }

        try {
            int weight = Integer.parseInt(weightStr);
            if (weight <= 0) {
                showError("Weight must be positive.");
                return;
            }
            routeManager.addBidirectionalEdge(from, to, weight);
            showInfo("Edge added successfully: " + from + " ↔ " + to + " (" + weight + ")");
            txtEdgeWeight.clear();
            comboFromNode.getSelectionModel().clearSelection();
            comboToNode.getSelectionModel().clearSelection();
        } catch (NumberFormatException e) {
            showError("Invalid weight. Must be a number.");
        }

        GraphHandler.saveGraph(routeManager.getGraph());

    }

    @FXML
    private void deleteNode() throws IOException {
        String node = comboDeleteNode.getValue();

        if (node == null) {
            showError("Please select a node to delete.");
            return;
        }

        if (!routeManager.hasNode(node)) {
            showError("Selected node does not exist.");
            return;
        }

        routeManager.removeNode(node);
        GraphHandler.saveGraph(routeManager.getGraph());

        showInfo("Node '" + node + "' deleted successfully.");
        updateComboBoxes();
    }


    @FXML
    private void viewGraph(){
        SceneHandler.changeSceneToViewGraph();
    }

    @FXML
    private void resetGraph() {
        routeManager.clearGraph();
        updateComboBoxes();
        lblStatus.setText("Graph has been reset successfully.");
    }

    private void showError(String message) {
        lblStatus.setText("Error: " + message);
    }

    private void showInfo(String message) {
        lblStatus.setText(message);
    }

    private void updateComboBoxes() {
        List<String> nodes = routeManager.getAllNodes();
        ObservableList<String> nodeList = FXCollections.observableArrayList(nodes);
        comboFromNode.setItems(nodeList);
        comboToNode.setItems(nodeList);
        comboDeleteNode.setItems(nodeList);
    }
}