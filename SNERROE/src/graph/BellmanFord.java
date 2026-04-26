package graph;

import exceptions.DataStructureException;

public class BellmanFord {

    // =========================
    // EDGE CLASS
    // =========================
    public static class Edge {
        public int src, dest, weight;

        public Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }
   //demo
    public void demo() {
    try {
        Edge[] edges = {
            new Edge(0, 1, 5),
            new Edge(0, 2, 7),
            new Edge(1, 3, 10),
            new Edge(2, 3, 8)
        };

        shortestPath(4, edges, 0);

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}

    // =========================
    // BELLMAN-FORD ALGORITHM
    // =========================
    public void shortestPath(int vertices, Edge[] edges, int source)
            throws DataStructureException {

        // -------------------------
        // VALIDATION (IMPORTANT)
        // -------------------------
        if (edges == null || edges.length == 0) {
            throw new DataStructureException("Edge list is empty", "EMPTY_GRAPH");
        }

        if (vertices <= 0) {
            throw new DataStructureException("Invalid number of vertices", "INVALID_VERTICES");
        }

        if (source < 0 || source >= vertices) {
            throw new DataStructureException("Invalid source node", "INVALID_SOURCE");
        }

        // -------------------------
        // INITIALIZATION
        // -------------------------
        int[] distance = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            distance[i] = Integer.MAX_VALUE;
        }

        distance[source] = 0;

        // -------------------------
        // RELAX EDGES (V - 1 TIMES)
        // -------------------------
        for (int i = 0; i < vertices - 1; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (edge == null) continue;

                if (distance[edge.src] != Integer.MAX_VALUE &&
                        distance[edge.src] + edge.weight < distance[edge.dest]) {

                    distance[edge.dest] =
                            distance[edge.src] + edge.weight;

                    updated = true;
                }
            }

            // Optimization: stop early if no update
            if (!updated) break;
        }

        // -------------------------
        // NEGATIVE CYCLE CHECK
        // -------------------------
        for (Edge edge : edges) {

            if (edge == null) continue;

            if (distance[edge.src] != Integer.MAX_VALUE &&
                    distance[edge.src] + edge.weight < distance[edge.dest]) {

                throw new DataStructureException(
                        "Negative cycle detected in graph",
                        "NEGATIVE_CYCLE"
                );
            }
        }

        // -------------------------
        // OUTPUT RESULTS
        // -------------------------
        System.out.println("\nShortest distances from source " + source + ":");

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println(i + " → INF");
            } else {
                System.out.println(i + " → " + distance[i]);
            }
        }
    }
}