
package com.mycompany.fooddelivery;

import java.util.*;

public class route {

    private Map<String, List<Edge>> graph = new HashMap<>();

    static class Edge {
        String destination;
        double distance;

        Edge(String destination, double distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    public void addRoad(String from, String to, double distance) {

        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, distance));
        graph.get(to).add(new Edge(from, distance));
    }

    public LinkedList<String> Shortestroute(
            String start, String destination) {

        Map<String, Double> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        PriorityQueue<String> queue = new PriorityQueue<>(
                Comparator.comparingDouble(distances::get));

        for (String location : graph.keySet()) {
            distances.put(location, Double.MAX_VALUE);
        }

        if (!distances.containsKey(start)
                || !distances.containsKey(destination)) {
            return null;
        }

        distances.put(start, 0.0);
        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destination)) {
                break;
            }

            for (Edge edge : graph.get(current)) {

                double newDistance =
                        distances.get(current) + edge.distance;

                if (newDistance < distances.get(edge.destination)) {

                    distances.put(edge.destination, newDistance);
                    previous.put(edge.destination, current);

                    queue.remove(edge.destination);
                    queue.add(edge.destination);
                }
            }
        }

        if (distances.get(destination) == Double.MAX_VALUE) {
            return null;
        }

        LinkedList<String> path = new LinkedList<>();

        String current = destination;

        while (current != null) {
            path.addFirst(current);
            current = previous.get(current);
        }

        System.out.println("Shortest Route: " + path);
        System.out.println("Total Distance: "
                + distances.get(destination) + " km");

        return path;
    }

    public double getDistance(
            String start, String destination) {

        LinkedList<String> path =
                Shortestroute(start, destination);

        if (path == null) {
            return -1;
        }

        double total = 0;

        for (int i = 0; i < path.size() - 1; i++) {

            String from = path.get(i);
            String to = path.get(i + 1);

            for (Edge edge : graph.get(from)) {

                if (edge.destination.equals(to)) {
                    total += edge.distance;
                    break;
                }
            }
        }

        return total;
    }
}
