package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.*;
import com.example.swiftdeliver.utils.AccessUser;
import com.example.swiftdeliver.database.UserDatabase;
import com.example.swiftdeliver.utils.OrderHistoryLinkedList;
import javafx.application.Platform;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import java.io.IOException;

public class ManageOrdersController {

    @FXML private Label totalOrdersLabel;
    @FXML private Label pendingOrdersLabel;
    @FXML private Label inTransitOrdersLabel;
    @FXML private Label deliveredOrdersLabel;

    @FXML private Label nextOrderIdLabel;
    @FXML private Label nextOrderCustomerLabel;
    @FXML private Label nextOrderFromToLabel;
    @FXML private Label nextOrderPriorityLabel;

    @FXML private VBox nextOrderPreviewVBox;
    @FXML private TableView<Order> ordersTableView;
    @FXML private Label currentOrderIdLabel;
    @FXML private Label currentCustomerNameLabel;
    @FXML private Label currentFromToLabel;
    @FXML private Label currentPriorityLabel;
    @FXML private Label currentStatusLabel;
    @FXML private Label currentDistanceLabel;
    @FXML private Label currentRouteLabel;
    @FXML private Label currentTruckPositionLabel;

    private Order currentOrder;

    @FXML
    private void initialize() {
        OrderManager.loadOrders();
        updateStats();
        showNextOrderPreview();
        setupOrdersTable();
    }

    private void updateStats() {
        totalOrdersLabel.setText("Total: " + OrderManager.allOrders.size());
        pendingOrdersLabel.setText("Pending: " + OrderManager.getPendingCount());
        inTransitOrdersLabel.setText("In-Transit: " + OrderManager.getInTransitCount());
        deliveredOrdersLabel.setText("Delivered: " + OrderManager.getCompletedCount());
    }

    @FXML
    private void showNextOrderPreview() {
        Order next = OrderManager.pendingOrders.peek();
        if (next != null) {
            nextOrderIdLabel.setText("ID: " + next.getOrderId());
            nextOrderCustomerLabel.setText("Customer: " + next.getCustomerName());
            nextOrderFromToLabel.setText("From → To: " + next.getSource() + " → " + next.getDestination());
            nextOrderPriorityLabel.setText("Priority: " + (next.isUrgent() ? "Urgent" : "Normal"));
        } else {
            nextOrderIdLabel.setText("ID: -");
            nextOrderCustomerLabel.setText("Customer: -");
            nextOrderFromToLabel.setText("From → To: -");
            nextOrderPriorityLabel.setText("Priority: -");
        }
    }

    @FXML
    private void handleStartDelivery() throws IOException {
        if (!OrderManager.hasOrders()) {
            currentTruckPositionLabel.setText("");
            return;
        }

        currentOrder = OrderManager.getNextOrder();
        if (currentOrder == null) return;

        DeliverySimulator simulator = new DeliverySimulator(RouteManager.getInstance());
        RouteManager.RouteResult result = simulator.getDeliveryResult(currentOrder);

        if (result == null || result.path.isEmpty()) {
            currentRouteLabel.setText("No route found");
            return;
        }

        currentOrder.setPath(result.path);
        currentOrder.setDistance(result.distance);

        currentOrderIdLabel.setText("Order ID: " + currentOrder.getOrderId());
        currentCustomerNameLabel.setText("Customer: " + currentOrder.getCustomerName());
        currentFromToLabel.setText("From → To: " + currentOrder.getSource() + " → " + currentOrder.getDestination());
        currentPriorityLabel.setText("Priority: " + (currentOrder.isUrgent() ? "Urgent" : "Normal"));
        currentStatusLabel.setText("Status: " + currentOrder.getStatus());
        currentDistanceLabel.setText("Distance: " + currentOrder.getDistance() + " km");
        currentRouteLabel.setText("Route: " + String.join(" → ", result.path));

        new Thread(() -> {
            for (String node : result.path) {
                try {
                    Thread.sleep(1500); // 500ms delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Platform.runLater(() -> {
                    System.out.println("Truck moving → " + node);
                    currentTruckPositionLabel.setText("Truck moving → " + node);
                });
            }

            Platform.runLater(() -> {
                simulator.finishDelivery(currentOrder);

                currentOrder.setStatus("Completed");
                currentTruckPositionLabel.setText("✔ Order Delivered!");

                String username = currentOrder.getUsername();
                User orderUser = AccessUser.getUserByUsername(username);

                if (orderUser != null) {
                    OrderHistoryLinkedList.Node node = orderUser.getOrderHistory().getHead();

                    while (node != null) {
                        if (node.getData().getOrderId() == currentOrder.getOrderId()) {
                            Order userOrder1 = node.getData();
                            userOrder1.setStatus("Completed");
                            userOrder1.setDistance(currentOrder.getDistance());
                            userOrder1.setPath(currentOrder.getPath());
                        }
                        node = node.next;
                    }

                    OrderManager.saveOrders();
                    try {
                        UserDatabase.saveUsers();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

                currentStatusLabel.setText("Status: Completed");
                showNextOrderPreview();
                updateStats();
                ordersTableView.refresh();
            });
        }).start();
    }

    @FXML
    private void handleViewOrders() {
        ordersTableView.setVisible(true);
        nextOrderPreviewVBox.setVisible(false);

        ObservableList<Order> data = FXCollections.observableArrayList(OrderManager.allOrders);
        ordersTableView.setItems(data);
    }

    @FXML
    private void setupOrdersTable() {
        TableColumn<Order, Integer> colId = (TableColumn<Order, Integer>) ordersTableView.getColumns().get(0);
        colId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getOrderId()).asObject());

        TableColumn<Order, String> colCustomer = (TableColumn<Order, String>) ordersTableView.getColumns().get(1);
        colCustomer.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomerName()));

        TableColumn<Order, String> colFrom = (TableColumn<Order, String>) ordersTableView.getColumns().get(2);
        colFrom.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSource()));

        TableColumn<Order, String> colTo = (TableColumn<Order, String>) ordersTableView.getColumns().get(3);
        colTo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDestination()));

        TableColumn<Order, String> colPriority = (TableColumn<Order, String>) ordersTableView.getColumns().get(4);
        colPriority.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().isUrgent() ? "Urgent" : "Normal"));

        TableColumn<Order, String> colStatus = (TableColumn<Order, String>) ordersTableView.getColumns().get(5);
        colStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));

        TableColumn<Order, Integer> colDistance = (TableColumn<Order, Integer>) ordersTableView.getColumns().get(6);
        colDistance.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDistance()).asObject());

        ordersTableView.setItems(FXCollections.observableArrayList(OrderManager.allOrders));
    }
}