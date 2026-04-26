package main;

import avl.AmbulanceAVL;
import bst.ComplaintBST;
import fenwick.FenwickTree;
import graph.BellmanFord;
import graph.BellmanFord.Edge;
import graph.Dijkstra;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import segmenttree.SegmentTree;
import sorting.HeapSort;
import sorting.MergeSort;
import sorting.QuickSort;

public class BenchmarkEngine {

    private static final int SIZE = 10000;
    private int[] originalArray;

    public BenchmarkEngine() {
        generateData();
    }

    private void generateData() {
        originalArray = new int[SIZE];
        Random rand = new Random();

        for (int i = 0; i < SIZE; i++) {
            originalArray[i] = rand.nextInt(100000);
        }
    }

    private int[] copyArray() {
        return Arrays.copyOf(originalArray, originalArray.length);
    }

    // =========================
    // SORTING
    // =========================
    public void benchmarkSorting() {
        StringBuilder result = new StringBuilder();

        System.out.println("\n=== SORTING BENCHMARK ===");
         result.append("=== SORTING BENCHMARK ===\n");


        int[] a1 = copyArray();
        int[] a2 = copyArray();
        int[] a3 = copyArray();

        MergeSort ms = new MergeSort();
        QuickSort qs = new QuickSort();
        HeapSort hs = new HeapSort();

        long start, end;

        start = System.nanoTime();
        ms.sort(a1, 0, a1.length - 1);   // FIXED
        end = System.nanoTime();
        System.out.println("MergeSort: " + (end - start));
         result.append("MergeSort Time: ").append(end - start).append("\n");

        start = System.nanoTime();
        qs.sort(a2, 0, a2.length - 1);   // FIXED
        end = System.nanoTime();
        System.out.println("QuickSort: " + (end - start));
         result.append("QuickSort Time: ").append(end - start).append("\n");

        start = System.nanoTime();
        hs.sort(a3);   // OK
        end = System.nanoTime();
        System.out.println("HeapSort: " + (end - start));
        result.append("HeapSort Time: ").append(end - start).append("\n");
        writeBenchmarkToFile(result.toString());
    }

    // =========================
    // GRAPH
    // =========================
    public void benchmarkGraphAlgorithms() {

        StringBuilder result = new StringBuilder();
        System.out.println("\n=== GRAPH BENCHMARK ===");
           result.append("=== GRAPH BENCHMARK ===\n");

        Dijkstra dijkstra = new Dijkstra();
        BellmanFord bellmanFord = new BellmanFord();

        long start, end;

        // ---- Dijkstra DEMO ----
        start = System.nanoTime();
        dijkstra.demo();
        end = System.nanoTime();
        System.out.println("Dijkstra: " + (end - start));
            result.append("Dijkstra Time: ").append(end - start).append("\n");

        // ---- Bellman Ford DEMO ----
        try {
            start = System.nanoTime();

            Edge[] edges = new Edge[] {
                    new Edge(0, 1, 5),
                    new Edge(0, 2, 7),
                    new Edge(1, 3, 10),
                    new Edge(2, 3, 8)
            };

            bellmanFord.shortestPath(4, edges, 0);

            end = System.nanoTime();
            System.out.println("BellmanFord: " + (end - start));
             result.append("BellmanFor Time: ").append(end - start).append("\n");
             writeBenchmarkToFile(result.toString());
        } catch (Exception e) {
            System.out.println("BellmanFord Error: " + e.getMessage());
        }
    }

    // =========================
    // TREES
    // =========================
    public void benchmarkTrees() {

        StringBuilder result = new StringBuilder();
        System.out.println("\n=== TREE BENCHMARK ===");
        result.append("=== TREE BENCHMARK ===\n");
        ComplaintBST bst = new ComplaintBST();
        AmbulanceAVL avl = new AmbulanceAVL();

        long start, end;

        // BST
        start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            bst.insert(i);
        }

        end = System.nanoTime();
        System.out.println("BST Insert: " + (end - start));
        result.append("BST INSERT Time: ").append(end - start).append("\n");
        // AVL
        start = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            avl.insert(i);
        }

        end = System.nanoTime();
        System.out.println("AVL Insert: " + (end - start));
          result.append("AVL INSERT Time: ").append(end - start).append("\n");
          writeBenchmarkToFile(result.toString());
    }

    // =========================
    // RANGE STRUCTURES
    // =========================
    public void benchmarkRangeStructures() {

        System.out.println("\n=== RANGE STRUCTURES ===");

        int[] sample = {10, 20, 30, 40, 50};

        SegmentTree st = new SegmentTree(sample); // FIXED
        FenwickTree ft = new FenwickTree(100);

        st.demo();
        ft.demo();
    }

    // =========================
    // RUN ALL
    // =========================
    public void runAllBenchmarks() {
        benchmarkSorting();
        benchmarkTrees();
        benchmarkGraphAlgorithms();
        benchmarkRangeStructures();
    }

    //Write to File
    public void writeBenchmarkToFile(String data) {

    try (FileWriter writer =
         new FileWriter("src/logs/benchmark_results.txt", true)) {

        writer.write(data);
        writer.write("\n");
        writer.flush();

        System.out.println("[INFO] benchmark_results.txt updated");

    } catch (IOException e) {
        System.out.println("Benchmark file error: " + e.getMessage());
    }
}

    public void demo() {
        runAllBenchmarks();
    }
}