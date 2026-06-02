package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.utils.UserLinkedList;
import com.example.swiftdeliver.database.UserDatabase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class userTableAdminDashboardController{

    @FXML
    private TableView<User> userTable;

    @FXML
    private TableColumn<User, String> colFirstName;
    @FXML
    private TableColumn<User, String> colLastName;
    @FXML
    private TableColumn<User, String> colUsername;
    @FXML
    private TableColumn<User, String> colPhoneNo;
    @FXML
    private TableColumn<User, String> colCity;
    @FXML
    private TableColumn<User, String> colCountry;

    @FXML
    public void initialize() {
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colPhoneNo.setCellValueFactory(new PropertyValueFactory<>("phoneNo"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));

        ObservableList<User> users = FXCollections.observableArrayList();


        UserLinkedList.Node temp = UserDatabase.users.getHead();
        while (temp != null) {
            users.add(temp.getData());
            temp = temp.getNext();
        }

        userTable.setItems(users);
        userTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    }
}

