package main;

import avl.AmbulanceAVL;
import bst.ComplaintBST;
import btree.HospitalBTree;
import divideconquer.RegionalProcessor;
import dp.RescueOptimizationDP;
import fenwick.FenwickTree;
import graph.BFS;
import graph.BellmanFord;
import graph.DFS;
import graph.Dijkstra;
import graph.FloydWarshall;
import graph.Graph;
import graph.KruskalMST;
import graph.PrimMST;
import greedy.ResourceAllocator;
import huffman.HuffmanCoding;
import priorityqueue.EmergencyPriorityQueue;
import segmenttree.SegmentTree;
import sorting.SortBenchmark;
import utils.Logger;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println(" SMART NATIONAL EMERGENCY RESPONSE ENGINE ");
        System.out.println("==================================================");

         Logger logger = new Logger();
         logger.demo();
        /*
         * 1. BST - Citizen Complaint Records
         */
        System.out.println("\n--- BINARY SEARCH TREE (Citizen Complaints) ---");
        ComplaintBST complaintBST = new ComplaintBST();
        complaintBST.demo();

        /*
         * 2. AVL Tree - Ambulance Availability
         */
        System.out.println("\n--- AVL TREE (Ambulance Availability) ---");
        AmbulanceAVL ambulanceAVL = new AmbulanceAVL();
        ambulanceAVL.demo();

        /*
         * 3. B-Tree - Hospital Database
         */
        System.out.println("\n--- B-TREE (Hospital Database) ---");
        HospitalBTree hospitalBTree = new HospitalBTree(10);
        hospitalBTree.demo();

        /*
         * 4. Priority Queue - Emergency Dispatch
         */
        System.out.println("\n--- PRIORITY QUEUE (Emergency Dispatch) ---");
        EmergencyPriorityQueue priorityQueue = new EmergencyPriorityQueue();
        priorityQueue.demo();

        /*
         * 5. Greedy Algorithm - Resource Allocation
         */
        System.out.println("\n--- GREEDY ALGORITHM (Resource Allocation) ---");
        ResourceAllocator allocator = new ResourceAllocator();
        allocator.demo();

        /*
         * 6. Huffman Coding - Log Compression
         */
        System.out.println("\n--- HUFFMAN CODING (Log Compression) ---");
        HuffmanCoding huffman = new HuffmanCoding();
        huffman.demo();

        /*
         * 7. Graph + BFS + DFS
         */
        System.out.println("\n--- GRAPH + BFS + DFS ---");
        Graph graph = new Graph();
        graph.demo();

        BFS bfs = new BFS();
        bfs.demo();

        DFS dfs = new DFS();
        dfs.demo();

        /*
         * 8. Shortest Path Algorithms
         */
        System.out.println("\n--- DIJKSTRA ALGORITHM ---");
        Dijkstra dijkstra = new Dijkstra();
        dijkstra.demo();

        System.out.println("\n--- BELLMAN FORD ALGORITHM ---");
        BellmanFord bellmanFord = new BellmanFord();
        bellmanFord.demo();

        System.out.println("\n--- FLOYD WARSHALL ALGORITHM ---");
        FloydWarshall floydWarshall = new FloydWarshall();
        floydWarshall.demo();

        /*
         * 9. Minimum Spanning Tree
         */
        System.out.println("\n--- PRIM MST ---");
        PrimMST prim = new PrimMST();
        prim.demo();

        System.out.println("\n--- KRUSKAL MST ---");
        KruskalMST kruskal = new KruskalMST();
        kruskal.demo();

        /*
         * 10. Segment Tree
         */
        System.out.println("\n--- SEGMENT TREE (ICU Bed Monitoring) ---");
        int[] sample = {10, 20, 30, 40, 50};
        SegmentTree segmentTree = new SegmentTree(sample);
        segmentTree.demo();

        /*
         * 11. Fenwick Tree
         */
        System.out.println("\n--- FENWICK TREE (Emergency Statistics) ---");
        FenwickTree fenwickTree = new FenwickTree(100);
        fenwickTree.demo();

        /*
         * 12. Divide and Conquer
         */
        System.out.println("\n--- DIVIDE AND CONQUER (Regional Processing) ---");
        RegionalProcessor processor = new RegionalProcessor();
        processor.demo();

        /*
         * 13. Sorting Benchmark
         */
        System.out.println("\n--- SORTING ALGORITHMS BENCHMARK ---");
        SortBenchmark sortBenchmark = new SortBenchmark();
        sortBenchmark.demo();

        /*
         * 14. Dynamic Programming
         */
        System.out.println("\n--- DYNAMIC PROGRAMMING (Rescue Optimization) ---");
        RescueOptimizationDP dp = new RescueOptimizationDP();
        dp.demo();

         // 15.  BENCHMARK ENGINE (CALL HERE LAST)
        BenchmarkEngine benchmark = new BenchmarkEngine();
        benchmark.demo();

        /*
         * Final Report
         */
        System.out.println("\n==================================================");
        System.out.println(" SYSTEM EXECUTION COMPLETED SUCCESSFULLY ");
        System.out.println("==================================================");
    }
}