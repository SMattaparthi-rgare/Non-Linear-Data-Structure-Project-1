package graph;

import java.util.*;

public class DFS {

    /*
     * Depth First Search Traversal
     */
    public void traverse(Map<String, List<String>> graph, String start) {

        System.out.println("=== DFS Traversal ===");

        Set<String> visited = new HashSet<>();

        dfsRecursive(graph, start, visited);
    }

    /*
     * Recursive DFS Logic
     */
    private void dfsRecursive(
            Map<String, List<String>> graph,
            String current,
            Set<String> visited) {

        visited.add(current);
        System.out.println("Visited: " + current);

        for (String neighbor : graph.get(current)) {

            if (!visited.contains(neighbor)) {
                dfsRecursive(graph, neighbor, visited);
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
                Arrays.asList("RescueCamp"));

        graph.put("DisasterZone",
                Arrays.asList());

        graph.put("RescueCamp",
                Arrays.asList());

        traverse(graph, "ControlCenter");
    }
}