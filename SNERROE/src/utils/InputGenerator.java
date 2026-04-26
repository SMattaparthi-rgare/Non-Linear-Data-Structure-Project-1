package utils;

import java.util.Random;

public class InputGenerator {

    private final Random random = new Random();

    /*
     * Generate random emergency severity levels
     */
    public int[] generateSeverityData(int size, int maxValue) {

        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(maxValue) + 1;
        }

        return data;
    }

    /*
     * Generate random resource cost data
     */
    public int[] generateCostData(int size, int maxValue) {

        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(maxValue) + 1;
        }

        return data;
    }

    /*
     * Generate paired rescue dataset
     * (people rescued vs cost)
     */
    public void generateRescueData(
            int size,
            int maxPeople,
            int maxCost,
            int[] people,
            int[] cost
    ) {

        for (int i = 0; i < size; i++) {
            people[i] = random.nextInt(maxPeople) + 1;
            cost[i] = random.nextInt(maxCost) + 1;
        }
    }

    /*
     * Generate graph adjacency matrix
     */
    public int[][] generateGraph(int vertices, int maxWeight) {

        int[][] graph = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (i == j) {
                    graph[i][j] = 0;
                } else {
                    // Random weight (0 means no direct road sometimes)
                    graph[i][j] = random.nextInt(maxWeight);
                }
            }
        }

        return graph;
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Input Generator Demo ===");

        int[] severity =
                generateSeverityData(5, 100);

        System.out.print("Severity Data: ");
        for (int v : severity) {
            System.out.print(v + " ");
        }

        System.out.println();

        int[] cost =
                generateCostData(5, 10);

        System.out.print("Cost Data: ");
        for (int v : cost) {
            System.out.print(v + " ");
        }

        System.out.println();
    }
}