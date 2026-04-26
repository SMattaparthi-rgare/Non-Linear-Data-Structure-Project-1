package graph;

import java.util.*;

public class Dijkstra {

    /*
     * Shortest Path using Dijkstra Algorithm
     */
    public void shortestPath(Map<String, List<Graph.Edge>> graph, String source) {

        System.out.println("=== Dijkstra Shortest Path ===");

        Map<String, Integer> distance = new HashMap<>();
        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));

        // Initialize distances
        for (String vertex : graph.keySet()) {
            distance.put(vertex, Integer.MAX_VALUE);
        }

        distance.put(source, 0);
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Graph.Edge neighbor : graph.get(current.vertex)) {

                int newDistance =
                        distance.get(current.vertex) + neighbor.weight;

                if (newDistance < distance.get(neighbor.destination)) {

                    distance.put(neighbor.destination, newDistance);
                    pq.add(new Node(neighbor.destination, newDistance));
                }
            }
        }

        // Display shortest distances
        for (String vertex : distance.keySet()) {
            System.out.println(
                    source + " → " + vertex +
                    " = " + distance.get(vertex) + " km"
            );
        }
    }

    /*
     * Helper Node Class for Priority Queue
     */
    static class Node {
        String vertex;
        int distance;

        public Node(String vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        Map<String, List<Graph.Edge>> graph = new HashMap<>();

        graph.put("ControlCenter", new ArrayList<>());
        graph.put("Hospital", new ArrayList<>());
        graph.put("FireStation", new ArrayList<>());
        graph.put("DisasterZone", new ArrayList<>());

        graph.get("ControlCenter")
                .add(new Graph.Edge("Hospital", 5));

        graph.get("ControlCenter")
                .add(new Graph.Edge("FireStation", 7));

        graph.get("Hospital")
                .add(new Graph.Edge("DisasterZone", 10));

        graph.get("FireStation")
                .add(new Graph.Edge("DisasterZone", 8));

        shortestPath(graph, "ControlCenter");
    }
}