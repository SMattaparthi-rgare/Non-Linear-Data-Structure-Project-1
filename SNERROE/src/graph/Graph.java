package graph;

import java.util.*;

public class Graph {

    private Map<String, List<Edge>> adjList;

    /*
     * Edge Class
     */
    static class Edge {
        String destination;
        int weight;

        public Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    /*
     * Constructor
     */
    public Graph() {
        adjList = new HashMap<>();
    }

    /*
     * Add Vertex
     */
    public void addVertex(String vertex) {
        adjList.putIfAbsent(vertex, new ArrayList<>());
    }

    /*
     * Add Edge (Undirected Graph)
     */
    public void addEdge(String source, String destination, int weight) {
        addVertex(source);
        addVertex(destination);

        adjList.get(source).add(new Edge(destination, weight));
        adjList.get(destination).add(new Edge(source, weight));
    }

    /*
     * Display Graph
     */
    public void displayGraph() {
        System.out.println("=== Emergency Road Network Graph ===");

        for (String vertex : adjList.keySet()) {
            System.out.print(vertex + " -> ");

            for (Edge edge : adjList.get(vertex)) {
                System.out.print(
                        "[" + edge.destination +
                        ", " + edge.weight + " km] "
                );
            }

            System.out.println();
        }
    }

    /*
     * BFS Traversal
     */
    public void bfs(String start) {

        System.out.println("\n=== BFS Traversal ===");

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();
            System.out.println("Visited: " + current);

            for (Edge neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor.destination)) {
                    visited.add(neighbor.destination);
                    queue.add(neighbor.destination);
                }
            }
        }
    }

    /*
     * DFS Traversal
     */
    public void dfs(String start) {

        System.out.println("\n=== DFS Traversal ===");

        Set<String> visited = new HashSet<>();

        dfsRecursive(start, visited);
    }

    private void dfsRecursive(String vertex, Set<String> visited) {

        visited.add(vertex);
        System.out.println("Visited: " + vertex);

        for (Edge neighbor : adjList.get(vertex)) {
            if (!visited.contains(neighbor.destination)) {
                dfsRecursive(neighbor.destination, visited);
            }
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        addEdge("ControlCenter", "Hospital", 5);
        addEdge("ControlCenter", "FireStation", 7);
        addEdge("Hospital", "DisasterZone", 10);
        addEdge("FireStation", "DisasterZone", 8);
        addEdge("Hospital", "RescueCamp", 6);

        displayGraph();

        bfs("ControlCenter");
        dfs("ControlCenter");
    }
}