package com.example.swiftdeliver.classes;

import com.example.swiftdeliver.utils.OrderHistoryLinkedList;

public class User extends Person {

    private static final long serialVersionUID = 1L;

    public static int userCount = 0;
    private int userID;
    private double balance;
    private int totalDeliveries = 0;
    private OrderHistoryLinkedList orderHistory;

    public User(String firstName, String lastName, String username, String password, String phoneNo, Address address) {
        super(firstName, lastName, username, password, phoneNo, address);
        this.userID = userCount++;
        this.orderHistory = new OrderHistoryLinkedList();
    }

    public void setUserCount(int userCount) {
        this.userCount = userCount;
    }

    public int getUserCount() {
        return userCount;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getTotalDeliveries() {
        return totalDeliveries;
    }

    public void setTotalDeliveries(int totalDeliveries) {
        this.totalDeliveries = totalDeliveries;
    }

    public String getCity() {
        return address.getCity();
    }

    public String getCountry() {
        return address.getCountry();
    }

    public void addOrderToHistory(Order order) {
        orderHistory.add(order);
    }

    public OrderHistoryLinkedList getOrderHistory() {
        return orderHistory;
    }

    @Override
    public String toString() {
        return "User{" +
                "userID=" + userID +
                ", balance=" + balance +
                ", totalDeliveries=" + totalDeliveries + ", Username: " + getUsername() + ", Password: " + getPassword() +
                ", PhoneNo: " + getPhoneNo() + ", Address: " + getAddress() +
                '}';
    }
}
