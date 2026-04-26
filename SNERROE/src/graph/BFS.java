package graph;

import java.util.*;

public class BFS {

    /*
     * Breadth First Search Traversal
     */
    public void traverse(Map<String, List<String>> graph, String start) {

        System.out.println("=== BFS Traversal ===");

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        // Start node
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();
            System.out.println("Visited: " + current);

            // Visit all neighbors
            for (String neighbor : graph.get(current)) {

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("ControlCenter",
                Arrays.asList("Hospital", "FireStation"));

        graph.put("Hospital",
                Arrays.asList("DisasterZone", "RescueCamp"));

        graph.put("FireStation",
                Arrays.asList("DisasterZone"));

        graph.put("DisasterZone",
                Arrays.asList());

        graph.put("RescueCamp",
                Arrays.asList());

        traverse(graph, "ControlCenter");
    }
}