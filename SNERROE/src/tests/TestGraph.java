package tests;

import datastructures.graph.Graph;
import algorithms.graph.BFS;
import algorithms.graph.DFS;
import exceptions.DataStructureException;

public class TestGraph {

    public static void main(String[] args) {

        System.out.println("=== Graph Test: Emergency Road Network ===");

        try {

            // Create graph with 6 cities
            Graph graph = new Graph(6);

            // Add roads (edges)
            graph.addEdge(0, 1, 4); // Chennai -> Chengalpattu
            graph.addEdge(0, 2, 7); // Chennai -> Thiruvallur
            graph.addEdge(1, 3, 5); // Chengalpattu -> Villupuram
            graph.addEdge(2, 3, 2); // Thiruvallur -> Villupuram
            graph.addEdge(3, 4, 3); // Villupuram -> Trichy
            graph.addEdge(4, 5, 6); // Trichy -> Madurai
            graph.addEdge(1, 4, 10); // Chengalpattu -> Trichy

            System.out.println("\nBFS Traversal (From Chennai):");
            BFS bfs = new BFS();
            bfs.traverse(graph, 0);

            System.out.println("\n\nDFS Traversal (From Chennai):");
            DFS dfs = new DFS();
            dfs.traverse(graph, 0);

            System.out.println();

        } catch (DataStructureException e) {

            System.out.println("Graph Error Occurred:");
            System.out.println(e);
        }
    }
}