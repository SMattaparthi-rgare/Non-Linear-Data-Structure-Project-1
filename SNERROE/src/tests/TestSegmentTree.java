package tests;

import datastructures.segmenttree.SegmentTree;
import exceptions.DataStructureException;

public class TestSegmentTree {

    public static void main(String[] args) {

        System.out.println("=== Segment Tree Test: Resource Monitoring System ===");

        try {

            // Resource usage over time (e.g., ambulance usage per hour)
            int[] resourceUsage = {5, 3, 8, 6, 2, 7, 4, 1};

            SegmentTree st = new SegmentTree(resourceUsage);

            System.out.println("\nInitial Resource Usage:");
            st.printArray();

            // Range Query: total usage between time 2 to 6
            System.out.println("\nRange Sum Query (2 to 6):");
            int sum = st.rangeQuery(2, 6);
            System.out.println("Total Usage = " + sum);

            // Update: resource usage changes at index 3
            System.out.println("\nUpdating index 3 to value 10...");
            st.update(3, 10);

            System.out.println("\nUpdated Resource Usage:");
            st.printArray();

            // Query again after update
            System.out.println("\nRange Sum Query (2 to 6) after update:");
            sum = st.rangeQuery(2, 6);
            System.out.println("Total Usage = " + sum);

        } catch (DataStructureException e) {

            System.out.println("Segment Tree Error Occurred:");
            System.out.println(e);
        }
    }
}