package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.Order;
import com.example.swiftdeliver.utils.OrderHistoryLinkedList;
import com.example.swiftdeliver.utils.AccessUser;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class UserHistoryController {

    @FXML
    private TableView<Order> historyTable;

    @FXML
    private TableColumn<Order, String> fromCol;

    @FXML
    private TableColumn<Order, String> toCol;

    @FXML
    private TableColumn<Order, Boolean> urgentCol;

    @FXML
    private TableColumn<Order, String> statusCol;

    @FXML
    public void initialize() {

        fromCol.setCellValueFactory(
                new PropertyValueFactory<>("source")
        );

        toCol.setCellValueFactory(
                new PropertyValueFactory<>("destination")
        );

        urgentCol.setCellValueFactory(
                new PropertyValueFactory<>("urgent")
        );

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        OrderHistoryLinkedList history =
                AccessUser.getUser().getOrderHistory();

        if (history != null && !history.isEmpty()) {

            Order[] ordersArray = history.toArray();

            historyTable.setItems(
                    FXCollections.observableArrayList(ordersArray)
            );
        }
    }

}
