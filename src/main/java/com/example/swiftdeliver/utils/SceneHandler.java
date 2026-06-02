package com.example.swiftdeliver.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneHandler {

    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }
    public static void changeScene(String fxmlName, String title, boolean maximize) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneHandler.class.getResource("/com/example/swiftdeliver/" + fxmlName));
            Scene scene = new Scene(loader.load());
            stage.setTitle(title);
            stage.setScene(scene);
            stage.setMaximized(maximize);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            System.out.println("Failed to load FXML: " + fxmlName);
            e.printStackTrace();
        }
    }

    public static void changeSceneToViewGraph() {

        try {
            String fxmlName = "admin-view-graph.fxml";
            FXMLLoader loader = new FXMLLoader(SceneHandler.class.getResource("/com/example/swiftdeliver/" + fxmlName));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Delivery Graph");
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static class MyPQueue {

        private String[] keys;
        private int[] priorities;
        private int size;
        private int capacity;

        public MyPQueue(int capacity) {
            this.capacity = capacity;
            keys = new String[capacity];
            priorities = new int[capacity];
            size = 0;
        }

        public void add(String key, int priority) {
            if (size >= capacity) {
                throw new RuntimeException("PQ is full!");
            }
            keys[size] = key;
            priorities[size] = priority;
            size++;
        }

        public String poll() {
            if (size == 0) return null;

            int minIndex = 0;
            for (int i = 1; i < size; i++) {
                if (priorities[i] < priorities[minIndex]) {
                    minIndex = i;
                }
            }

            String key = keys[minIndex];

            for (int i = minIndex; i < size - 1; i++) {
                keys[i] = keys[i + 1];
                priorities[i] = priorities[i + 1];
            }
            size--;

            return key;
        }

        public boolean isEmpty() {
            return size == 0;
        }
    }
}
