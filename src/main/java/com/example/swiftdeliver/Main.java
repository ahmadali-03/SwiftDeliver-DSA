package com.example.swiftdeliver;

import com.example.swiftdeliver.classes.OrderManager;
import com.example.swiftdeliver.database.UserDatabase;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException, ClassNotFoundException {

        SceneHandler.setStage(stage);
        SceneHandler.changeScene("home.fxml", "SwiftDeliver", false);
        UserDatabase.loadUsers();
        OrderManager.loadOrders();

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
