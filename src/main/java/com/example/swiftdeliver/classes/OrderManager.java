package com.example.swiftdeliver.classes;

import com.example.swiftdeliver.utils.OrderHeap;

import java.io.*;
import java.util.ArrayList;

public class OrderManager {

    private static final String FILE_NAME = "orders.dat";

    public static OrderHeap pendingOrders = new OrderHeap();
    public static ArrayList<Order> allOrders = new ArrayList<>();

    public static void addOrder(Order order) {
        order.setStatus("Pending");
        pendingOrders.add(order);
        allOrders.add(order);
        saveOrders();
    }

    public static boolean hasOrders() {
        return !pendingOrders.isEmpty();
    }

    public static Order getNextOrder() {
        Order order = pendingOrders.poll();

        if (order != null){
            order.setStatus("Delivering");
        }
        saveOrders();
        return order;
    }

    public static void completeOrder(Order order) {
        order.setStatus("Completed");
        saveOrders();
    }

    public static int getPendingCount() {
        return (int) allOrders.stream().filter(o -> o.getStatus().equals("Pending")).count();
    }

    public static int getInTransitCount() {
        return (int) allOrders.stream().filter(o -> o.getStatus().equals("Delivering")).count();
    }

    public static int getCompletedCount() {
        return (int) allOrders.stream().filter(o -> o.getStatus().equals("Completed")).count();
    }

    public static void saveOrders() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(allOrders);
            oos.writeInt(Order.getCounter());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadOrders() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            allOrders = (ArrayList<Order>) ois.readObject();
            pendingOrders.clear();
            for (Order o : allOrders) {
                if (o.getStatus().equals("Pending")){
                    pendingOrders.add(o);
                }
            }

            Order.setCounter(ois.readInt());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No previous orders found.");
        }
    }
}