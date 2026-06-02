package com.example.swiftdeliver.classes;

import com.example.swiftdeliver.database.GraphHandler;
import com.example.swiftdeliver.utils.SceneHandler;

import java.io.Serializable;
import java.util.ArrayList;


import java.util.*;

public class RouteManager {

    static Map<String, ArrayList<Edge>> graph = new HashMap<>();

    private static RouteManager instance;

    private RouteManager() {
        try {
            graph = GraphHandler.loadGraph();

            if (graph == null){
                graph = new HashMap<>();
            }

        } catch (Exception e) {
            graph = new HashMap<>();
        }
    }

    public static RouteManager getInstance() {
        if (instance == null) {
            instance = new RouteManager();
        }

        return instance;
    }

    public static class Edge implements Serializable {
        private static final long serialVersionUID = 1L;
        String to;
        int weight;

        Edge(String t, int w) {
            to = t;
            weight = w;
        }

        public String getDestination() {
            return to;
        }

        public void setDestination(String to) {
            this.to = to;
        }

        public int getWeight() {
            return weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }
    }

    public void printAllNodes() {
        System.out.println("Graph Nodes and Connections:");
        if (graph.isEmpty()) {
            System.out.println("Graph is empty!");
            return;
        }
        for (String node : graph.keySet()) {
            System.out.print(node + " --> ");
            ArrayList<Edge> edges = graph.get(node);
            if (edges == null || edges.isEmpty()) {
                System.out.println("No connections");
            } else {
                for (Edge e : edges) {
                    System.out.print(e.getDestination() + "(" + e.getWeight() + ") ");
                }
                System.out.println();
            }
        }
    }

    public void addNode(String node) {
        graph.putIfAbsent(node, new ArrayList<>());
    }

    public void addBidirectionalEdge(String from, String to, int weight) {
        graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, weight));
        graph.computeIfAbsent(to, k -> new ArrayList<>()).add(new Edge(from, weight));
    }

    public static class RouteResult {
        public ArrayList<String> path;
        public int distance;

        public RouteResult(ArrayList<String> p, int d) {
            path = p;
            distance = d;
        }
    }

    public static RouteResult findShortestPath(String start, String end) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        SceneHandler.MyPQueue pq = new SceneHandler.MyPQueue(graph.size());

        for (String node : graph.keySet()) {
            dist.put(node, Integer.MAX_VALUE);
            parent.put(node, null);
        }

        dist.put(start, 0);
        pq.add(start, 0);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            if (current.equals(end)) break;

            for (Edge e : graph.get(current)) {
                int newDist = dist.get(current) + e.weight;

                if (newDist < dist.get(e.to)) {
                    dist.put(e.to, newDist);
                    parent.put(e.to, current);
                    pq.add(e.to, newDist);
                }
            }
        }

        ArrayList<String> path = new ArrayList<>();
        String node = end;

        while (node != null) {
            path.add(node);
            node = parent.get(node);
        }
        Collections.reverse(path);

        return new RouteResult(path, dist.get(end));
    }

    public boolean hasNode(String node) {
        return graph.containsKey(node);
    }

    public void removeNode(String node) {
        graph.remove(node);

        for (String key : graph.keySet()) {
            graph.get(key).removeIf(edge -> edge.getDestination().equals(node));
        }
    }

    public boolean isEmpty() {
        return graph.isEmpty();
    }

    public void clearGraph() {
        graph.clear();
    }

    public List<String> getAllNodes() {
        return new ArrayList<>(graph.keySet());
    }

    public List<String> getAllEdges() {

        List<String> edges = new ArrayList<>();

        for (String from : graph.keySet()) {
            for (Edge e : graph.get(from)) {

                    edges.add(from + " <--> " + e.to + " (weight: " + e.weight + ")");

            }
        }
        return edges;
    }

    public Map<String, ArrayList<Edge>> getGraph() {
        return graph;
    }

    public void setGraph(Map<String, ArrayList<Edge>> graph) {
        this.graph = graph;
    }
}
