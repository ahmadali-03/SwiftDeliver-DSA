package com.example.swiftdeliver.utils;

import com.example.swiftdeliver.classes.Order;

import java.util.ArrayList;

public class OrderHeap {

    private ArrayList<Order> heap = new ArrayList<>();

    public void add(Order order) {
        heap.add(order);
        heapifyUp(heap.size() - 1);
    }

    public Order poll() {
        if (heap.isEmpty()) return null;

        Order root = heap.get(0);
        Order last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    public Order peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void clear() {
        heap.clear();
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (compare(heap.get(index), heap.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else break;
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();

        while (index < size) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int smallest = index;

            if (left < size && compare(heap.get(left), heap.get(smallest)) < 0)
                smallest = left;

            if (right < size && compare(heap.get(right), heap.get(smallest)) < 0)
                smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else break;
        }
    }

    private int compare(Order o1, Order o2) {

        if (o1.isUrgent() && !o2.isUrgent()){
            return -1;
        }
        if (!o1.isUrgent() && o2.isUrgent()){
            return 1;
        }

        return Integer.compare(o1.getOrderId(), o2.getOrderId());
    }

    private void swap(int i, int j) {
        Order temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public static class OrderStack {

        private static class Node {
            Order data;
            Node next;

            Node(Order data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node top;

        public OrderStack() {
            top = null;
        }

        public void push(Order order) {
            Node node = new Node(order);
            node.next = top;
            top = node;
        }

        public Order pop() {
            if (isEmpty()) return null;
            Order order = top.data;
            top = top.next;
            return order;
        }

        public Order peek() {
            return (top != null) ? top.data : null;
        }

        public boolean isEmpty() {
            return top == null;
        }

        public void clear() {
            top = null;
        }
    }
}
