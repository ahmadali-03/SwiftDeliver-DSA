package com.example.swiftdeliver.utils;

import com.example.swiftdeliver.classes.Order;

import java.io.Serializable;

public class OrderHistoryLinkedList implements Serializable {

    public Node getHead() {
        return head;
    }

    public static class Node implements Serializable {
        Order data;
        public Node next;

        Node(Order data) {
            this.data = data;
            this.next = null;
        }

        public Order getData() {
            return data;
        }

        public void setData(Order currentOrder) {
            this.data = currentOrder;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public OrderHistoryLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void add(Order order) {
        Node newNode = new Node(order);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public Order[] toArray() {
        Order[] arr = new Order[size];
        Node current = head;
        int index = 0;

        while (current != null) {
            arr[index++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
