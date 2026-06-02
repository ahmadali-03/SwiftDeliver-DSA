package com.example.swiftdeliver.utils;

import com.example.swiftdeliver.classes.User;

import java.io.Serializable;

public class UserLinkedList implements Serializable {

    public class Node implements Serializable {
        User data;
        Node next;

        public Node(User data) {
            this.data = data;
            this.next = null;
        }

        public User getData() {
            return data;
        }

        public Node getNext() {
            return next;
        }
    }

    private Node head;
    private int size;

    public Node getHead() {
        return head;
    }

    public void addUser(User user) {
        Node newNode = new Node(user);

        if (head == null) {
            head = newNode;
            size++;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        size++;
    }

    public User searchUser(String username, String password) {
        Node temp = head;

        while (temp != null) {
            User u = temp.data;

            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }

            temp = temp.next;
        }

        return null;
    }

    public void printUsers() {
        int i = 1;
        Node temp = head;
        while (temp != null) {
            System.out.println(i + "- " + temp.data.getUsername());
            temp = temp.next;
        }
    }

    public int getSize(){
        return size;
    }

}
