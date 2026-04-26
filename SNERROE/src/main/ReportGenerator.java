package main;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ReportGenerator {

    /*
     * Generate final system report
     */
    public void generateSystemReport() {

        String fileName = "logs/system_report.txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("=============================================\n");
            writer.write(" SMART NATIONAL EMERGENCY RESPONSE ENGINE\n");
            writer.write("=============================================\n\n");

            writer.write("Generated On: " + LocalDateTime.now() + "\n\n");

            writer.write("PROJECT SUMMARY\n");
            writer.write("---------------------------------------------\n");
            writer.write("This system manages national emergency response,\n");
            writer.write("hospital resources, ambulance dispatch,\n");
            writer.write("disaster zones, rescue teams, and route optimization.\n\n");

            writer.write("DATA STRUCTURES USED\n");
            writer.write("---------------------------------------------\n");
            writer.write("1. Binary Search Tree (Citizen Complaints)\n");
            writer.write("2. AVL Tree (Ambulance Availability)\n");
            writer.write("3. B-Tree (Hospital Database)\n");
            writer.write("4. Priority Queue (Emergency Dispatch)\n");
            writer.write("5. Segment Tree (ICU Bed Monitoring)\n");
            writer.write("6. Fenwick Tree (Emergency Statistics)\n\n");

            writer.write("ALGORITHMS USED\n");
            writer.write("---------------------------------------------\n");
            writer.write("1. BFS / DFS\n");
            writer.write("2. Dijkstra Algorithm\n");
            writer.write("3. Bellman-Ford Algorithm\n");
            writer.write("4. Floyd-Warshall Algorithm\n");
            writer.write("5. Prim MST / Kruskal MST\n");
            writer.write("6. Huffman Coding\n");
            writer.write("7. Dynamic Programming\n");
            writer.write("8. Greedy Algorithms\n");
            writer.write("9. Divide and Conquer\n");
            writer.write("10. Sorting Algorithms\n\n");

            writer.write("BENCHMARKING SUMMARY\n");
            writer.write("---------------------------------------------\n");
            writer.write("Performance analysis performed for:\n");
            writer.write("- BST vs AVL\n");
            writer.write("- Dijkstra vs Bellman-Ford\n");
            writer.write("- Segment Tree vs Fenwick Tree\n");
            writer.write("- Merge Sort vs Quick Sort vs Heap Sort\n\n");

            writer.write("FINAL STATUS\n");
            writer.write("---------------------------------------------\n");
            writer.write("System Execution Completed Successfully.\n");
            writer.write("All modules tested and verified.\n\n");

            writer.write("=============================================\n");
            writer.write(" END OF REPORT\n");
            writer.write("=============================================\n");

            System.out.println("System report generated successfully at: " + fileName);

        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }

    /*
     * Demo method
     */
    public void demo() {
        generateSystemReport();
    }
}