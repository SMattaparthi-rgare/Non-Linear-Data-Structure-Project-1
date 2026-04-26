package graph;

public class FloydWarshall {

    private static final int INF = 99999;

    /*
     * All-Pairs Shortest Path
     */
    public void shortestPaths(int[][] graph) {

        int V = graph.length;
        int[][] dist = new int[V][V];

        // Copy original graph
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // Core Floyd-Warshall Logic
        for (int k = 0; k < V; k++) {

            for (int i = 0; i < V; i++) {

                for (int j = 0; j < V; j++) {

                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] =
                                dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist);
    }

    /*
     * Display Final Distance Matrix
     */
    private void printSolution(int[][] dist) {

        System.out.println("=== Floyd-Warshall Shortest Paths ===");

        for (int i = 0; i < dist.length; i++) {

            for (int j = 0; j < dist.length; j++) {

                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + "   ");
            }

            System.out.println();
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        int[][] graph = {
                {0, 5, INF, 10},
                {INF, 0, 3, INF},
                {INF, INF, 0, 1},
                {INF, INF, INF, 0}
        };

        shortestPaths(graph);
    }
}