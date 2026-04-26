package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KruskalMST {

    /*
     * Edge Class
     */
    static class Edge implements Comparable<Edge> {
        int source;
        int destination;
        int weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return this.weight - other.weight;
        }
    }

    /*
     * Subset Class for Union-Find
     */
    static class Subset {
        int parent;
        int rank;
    }

    /*
     * Find with Path Compression
     */
    private int find(Subset[] subsets, int i) {
        if (subsets[i].parent != i)
            subsets[i].parent =
                    find(subsets, subsets[i].parent);

        return subsets[i].parent;
    }

    /*
     * Union by Rank
     */
    private void union(Subset[] subsets, int x, int y) {

        int rootX = find(subsets, x);
        int rootY = find(subsets, y);

        if (subsets[rootX].rank < subsets[rootY].rank) {
            subsets[rootX].parent = rootY;
        }
        else if (subsets[rootX].rank > subsets[rootY].rank) {
            subsets[rootY].parent = rootX;
        }
        else {
            subsets[rootY].parent = rootX;
            subsets[rootX].rank++;
        }
    }

    /*
     * Kruskal MST Algorithm
     */
    public void findMST(int vertices, List<Edge> edges) {

        Collections.sort(edges);

        List<Edge> result = new ArrayList<>();

        Subset[] subsets = new Subset[vertices];

        for (int v = 0; v < vertices; v++) {
            subsets[v] = new Subset();
            subsets[v].parent = v;
            subsets[v].rank = 0;
        }

        for (Edge edge : edges) {

            int x = find(subsets, edge.source);
            int y = find(subsets, edge.destination);

            // Avoid cycle
            if (x != y) {
                result.add(edge);
                union(subsets, x, y);
            }
        }

        printMST(result);
    }

    /*
     * Print Final MST
     */
    private void printMST(List<Edge> result) {

        System.out.println("=== Kruskal MST ===");
        System.out.println("Edge \tWeight");

        for (Edge edge : result) {
            System.out.println(
                    edge.source + " - " +
                    edge.destination +
                    "\t" + edge.weight
            );
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        int vertices = 4;
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        findMST(vertices, edges);
    }
}