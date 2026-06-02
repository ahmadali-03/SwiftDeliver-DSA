package com.example.swiftdeliver.database;

import com.example.swiftdeliver.classes.RouteManager;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class GraphHandler {

    private static String graphFileName = "graph.dat";
    static File file = new File(graphFileName);

    public static void saveGraph(Map<String, ArrayList<RouteManager.Edge>> graph) throws IOException {
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(graph);
    }

    public static Map<String, ArrayList<RouteManager.Edge>> loadGraph() throws IOException, ClassNotFoundException {

        if (!file.exists()) {
            return new HashMap<>();
        }
        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        return (Map<String, ArrayList<RouteManager.Edge>>) ois.readObject();
    }
}
