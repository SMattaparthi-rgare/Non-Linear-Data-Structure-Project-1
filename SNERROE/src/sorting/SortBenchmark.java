package sorting;

import java.util.Random;

public class SortBenchmark {

    private final int SIZE = 10000;

    /*
     * Generate Random Data
     */
    private int[] generateData() {

        int[] data = new int[SIZE];
        Random rand = new Random();

        for (int i = 0; i < SIZE; i++) {
            data[i] = rand.nextInt(100000);
        }

        return data;
    }

    /*
     * Clone Array
     */
    private int[] cloneArray(int[] arr) {

        int[] copy = new int[arr.length];

        System.arraycopy(arr, 0, copy, 0, arr.length);

        return copy;
    }

    /*
     * Benchmark HeapSort
     */
    public long testHeapSort() {

        int[] data = generateData();

        HeapSort hs = new HeapSort();

        long start = System.nanoTime();

        hs.sort(data);

        long end = System.nanoTime();

        return end - start;
    }

    /*
     * Benchmark MergeSort
     */
    public long testMergeSort() {

        int[] data = generateData();

        MergeSort ms = new MergeSort();

        long start = System.nanoTime();

        ms.sort(data, 0, data.length - 1);

        long end = System.nanoTime();

        return end - start;
    }

    /*
     * Benchmark QuickSort
     */
    public long testQuickSort() {

        int[] data = generateData();

        QuickSort qs = new QuickSort();

        long start = System.nanoTime();

        qs.sort(data, 0, data.length - 1);

        long end = System.nanoTime();

        return end - start;
    }

    /*
     * Run Full Benchmark
     */
    public void runBenchmark() {

        System.out.println("=== Sorting Benchmark Report ===");

        long heapTime = testHeapSort();
        long mergeTime = testMergeSort();
        long quickTime = testQuickSort();

        System.out.println("HeapSort Time  (ns): " + heapTime);
        System.out.println("MergeSort Time (ns): " + mergeTime);
        System.out.println("QuickSort Time (ns): " + quickTime);

        System.out.println("\n=== Fastest Algorithm ===");

        long min = Math.min(heapTime, Math.min(mergeTime, quickTime));

        if (min == heapTime) {
            System.out.println("HeapSort is fastest");
        } else if (min == mergeTime) {
            System.out.println("MergeSort is fastest");
        } else {
            System.out.println("QuickSort is fastest");
        }
    }

    /*
     * Demo Method
     */
    public void demo() {
        runBenchmark();
    }
}