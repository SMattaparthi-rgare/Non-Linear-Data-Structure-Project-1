package tests;

import benchmark.SortBenchmark;
import algorithms.sorting.MergeSort;
import algorithms.sorting.QuickSort;
import algorithms.sorting.HeapSort;
import utils.InputGenerator;

public class TestBenchmark {

    public static void main(String[] args) {

        System.out.println("=== Sorting Algorithms Benchmark Test ===");

        // Generate test data
        InputGenerator generator = new InputGenerator();
        int size = 10000;

        int[] data1 = generator.generateSeverityData(size, 100000);
        int[] data2 = data1.clone();
        int[] data3 = data1.clone();

        SortBenchmark benchmark = new SortBenchmark();

        // Merge Sort Benchmark
        System.out.println("\n--- Merge Sort ---");
        long mergeTime = benchmark.measureTime(() -> {
            MergeSort.sort(data1);
        });
        System.out.println("Time: " + mergeTime + " ms");

        // Quick Sort Benchmark
        System.out.println("\n--- Quick Sort ---");
        long quickTime = benchmark.measureTime(() -> {
            QuickSort.sort(data2);
        });
        System.out.println("Time: " + quickTime + " ms");

        // Heap Sort Benchmark
        System.out.println("\n--- Heap Sort ---");
        long heapTime = benchmark.measureTime(() -> {
            HeapSort.sort(data3);
        });
        System.out.println("Time: " + heapTime + " ms");

        // Summary
        System.out.println("\n=== Performance Summary ===");
        System.out.println("Merge Sort: " + mergeTime + " ms");
        System.out.println("Quick Sort: " + quickTime + " ms");
        System.out.println("Heap Sort: " + heapTime + " ms");

        System.out.println("\nFastest Algorithm Determination Complete.");
    }
}