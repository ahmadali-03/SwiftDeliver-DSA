package com.example.swiftdeliver.controller;

import com.example.swiftdeliver.classes.RouteManager;
import com.example.swiftdeliver.classes.RouteManager.Edge;
import com.example.swiftdeliver.utils.SceneHandler;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import java.util.*;

public class AdminViewGraphController {

    @FXML
    private Pane graphPane;

    private RouteManager routeManager;

    private double centerX = 400;
    private double centerY = 300;
    private double radius = 200;

    public void initialize() {
        routeManager = RouteManager.getInstance();
        drawGraph();
    }

    private void drawGraph() {
        graphPane.getChildren().clear();
        Map<String, ArrayList<Edge>> graph = routeManager.getGraph();
        List<String> nodes = new ArrayList<>(graph.keySet());
        int n = nodes.size();

        Map<String, double[]> positions = new HashMap<>();

        for (int i = 0; i < n; i++) {

            double angle = 2 * Math.PI * i / n;
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);
            positions.put(nodes.get(i), new double[]{x, y});
        }

        for (String from : graph.keySet()) {
            for (Edge e : graph.get(from)) {
                if (from.compareTo(e.getDestination()) < 0) {
                    double[] fromPos = positions.get(from);
                    double[] toPos = positions.get(e.getDestination());
                    Line line = new Line(fromPos[0], fromPos[1], toPos[0], toPos[1]);
                    line.setStroke(Color.GRAY);
                    graphPane.getChildren().add(line);

                    Text wLabel = new Text((fromPos[0]+toPos[0])/2, (fromPos[1]+toPos[1])/2,
                            String.valueOf(e.getWeight()));
                    graphPane.getChildren().add(wLabel);
                }
            }
        }

        for (String node : nodes) {
            double[] pos = positions.get(node);
            Circle circle = new Circle(pos[0], pos[1], 20);
            circle.setFill(Color.LIGHTBLUE);
            circle.setStroke(Color.BLACK);

            Text label = new Text(pos[0]-10, pos[1]+5, node);

            graphPane.getChildren().addAll(circle, label);
        }

        RouteManager.getInstance().printAllNodes();
    }

}
