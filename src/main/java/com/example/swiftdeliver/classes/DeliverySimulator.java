package com.example.swiftdeliver.classes;

import java.util.ArrayList;

public class DeliverySimulator {

    private RouteManager routeManager;
    public static RouteManager.RouteResult result;

    public DeliverySimulator(RouteManager routeManager) {
        this.routeManager = routeManager;
    }

    public Order startNextDelivery() {
        if (!OrderManager.hasOrders()){
            return null;
        }

        return OrderManager.getNextOrder();
    }

    public RouteManager.RouteResult getDeliveryResult(Order order) {

        DeliverySimulator simulator = new DeliverySimulator(RouteManager.getInstance());
        ArrayList<String> path = simulator.getDeliveryPath(order);

        int distance = simulator.getDistance();

        return new RouteManager.RouteResult(path, distance);
    }

    public ArrayList<String> getDeliveryPath(Order order) {

        result = routeManager.findShortestPath(order.getSource(), order.getDestination());

        return result.path;
    }


    public int getDistance() {

        if (result == null) {
            return 0;
        }
        else {
            return result.distance;
        }
    }

    public void finishDelivery(Order order) {
        OrderManager.completeOrder(order);
    }
}