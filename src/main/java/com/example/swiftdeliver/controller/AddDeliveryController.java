package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.Order;
import com.example.swiftdeliver.classes.OrderManager;
import com.example.swiftdeliver.classes.RouteManager;
import com.example.swiftdeliver.database.UserDatabase;
import com.example.swiftdeliver.utils.AccessUser;
import com.example.swiftdeliver.utils.OrderHeap;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;

public class AddDeliveryController {

    @FXML
    private ListView<String> locationsList;
    @FXML
    private ChoiceBox<String> fromChoice;
    @FXML
    private ChoiceBox<String> toChoice;
    @FXML
    private TextField contentsField;
    @FXML
    private CheckBox urgentCheck;
    @FXML
    private VBox inputPane;
    @FXML
    private VBox summaryPane;
    @FXML
    private Label statusLabel;

    @FXML
    private Label summaryFrom, summaryTo, summaryUrgent, summaryTime, summaryRoute, summaryPrice;

    private List<String> locations;

    private OrderHeap.OrderStack tempOrderStack = new OrderHeap.OrderStack();

    @FXML
    public void initialize() {
        locations = List.copyOf(RouteManager.getInstance().getAllNodes());
        if (locations.isEmpty()) {
            statusLabel.setText("No routes available. Please contact admin.");
            return;
        }

        locationsList.setItems(FXCollections.observableArrayList(locations));
        fromChoice.setItems(FXCollections.observableArrayList(locations));
        toChoice.setItems(FXCollections.observableArrayList(locations));
    }

    @FXML
    private void next() {
        String from = fromChoice.getValue();
        String to = toChoice.getValue();
        String contents = contentsField.getText().trim();

        if (from == null || to == null || contents.isEmpty()) {
            statusLabel.setText("Please fill all fields.");
            return;
        }

        if (from.equals(to)) {
            statusLabel.setText("From and To cannot be the same.");
            return;
        }

        statusLabel.setText("");

        summaryFrom.setText(from);
        summaryTo.setText(to);
        summaryUrgent.setText(urgentCheck.isSelected() ? "Yes" : "No");
        RouteManager.RouteResult result = RouteManager.findShortestPath(from, to);
        summaryRoute.setText(String.join(" -> ", result.path));

        summaryTime.setText(result.distance + " km");
        summaryPrice.setText(String.valueOf(result.distance * 20));
        inputPane.setVisible(false);
        inputPane.setManaged(false);
        summaryPane.setVisible(true);
        summaryPane.setManaged(true);
    }

    @FXML
    private void backToEdit() {
        summaryPane.setVisible(false);
        summaryPane.setManaged(false);
        inputPane.setVisible(true);
        inputPane.setManaged(true);
    }

    @FXML
    private void createDelivery() throws IOException {
        String from = fromChoice.getValue();
        String to = toChoice.getValue();
        String contents = contentsField.getText().trim();
        boolean urgent = urgentCheck.isSelected();

        RouteManager.RouteResult pathResult = RouteManager.findShortestPath(from, to);

        if (pathResult == null || pathResult.path.isEmpty() || pathResult.distance == Integer.MAX_VALUE) {
            statusLabel.setText("Cannot create delivery: No route found.");
            return;
        }

        double cost = pathResult.distance * 20;
        double userBalance = AccessUser.getUser().getBalance();

        if (userBalance < cost) {
            statusLabel.setText("Insufficient balance to place order. Required: " + cost + ", Your Balance: " + userBalance);
            return;
        }

        Order order = new Order(AccessUser.getUser().getFirstName(), AccessUser.getUser().getUsername(), from, to, urgent);
        order.setPath(pathResult.path);
        order.setDistance(pathResult.distance);

        tempOrderStack.push(order);

        statusLabel.setText("Delivery added temporarily. You can undo before finalizing.");

        contentsField.clear();
        urgentCheck.setSelected(false);
        fromChoice.setValue(null);
        toChoice.setValue(null);

        backToEdit();
    }

    @FXML
    private void undoLastDelivery() {
        if (!tempOrderStack.isEmpty()) {
            Order removedOrder = tempOrderStack.pop();
            statusLabel.setText("Last delivery undone: " + removedOrder.getDestination());
        } else {
            statusLabel.setText("No temporary deliveries to undo.");
        }
    }

    @FXML
    private void finalizeOrders() throws IOException {
        while (!tempOrderStack.isEmpty()) {
            Order order = tempOrderStack.pop();
            OrderManager.addOrder(order);
            AccessUser.getUser().addOrderToHistory(order);

            double cost = order.getDistance() * 20;
            AccessUser.getUser().setBalance(AccessUser.getUser().getBalance() - cost);
            AccessUser.getUser().setTotalDeliveries(AccessUser.getUser().getTotalDeliveries() + 1);
        }

        UserDatabase.saveUsers();
        statusLabel.setText("All temporary deliveries saved successfully!");
    }
}
