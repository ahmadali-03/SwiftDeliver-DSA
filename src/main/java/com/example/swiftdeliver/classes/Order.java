package com.example.swiftdeliver.classes;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Order implements Serializable {

    private static final long serialVersionUID = 2597453470581963019L;
    private static int counter = 1;

    private int orderId;
    private String customerName;
    private String sourceNode;
    private String destinationNode;
    private boolean isUrgent;
    private String status;
    private int distance;
    private String username;
    private List<String> path;

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Order.counter = counter;
    }

    public Order(String customerName, String username, String sourceNode, String destinationNode, boolean isUrgent) {
        this.orderId = counter++;
        this.customerName = customerName;
        this.sourceNode = sourceNode;
        this.destinationNode = destinationNode;
        this.isUrgent = isUrgent;
        this.username = username;
        this.status = "Pending";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public String getSource() {
        return sourceNode;
    }

    public String getDestination() {
        return destinationNode;
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public boolean isUrgent() { return isUrgent; }
    public String getStatus() { return status; }
    public void setStatus(String s) { status = s; }
    public List<String> getPath() { return path; }
    public void setPath(List<String> path) { this.path = path; }

    @Override
    public String toString() {
        return "[Order " + orderId + "] " + customerName +
                " | From: " + sourceNode +
                " | To: " + destinationNode +
                " | Urgent: " + isUrgent +
                " | Status: " + status;
    }

}
