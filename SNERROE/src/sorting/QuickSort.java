package sorting;

import java.util.Arrays;

public class QuickSort {

    /*
     * Main QuickSort Method
     */
    public void sort(int[] arr, int low, int high) {

        if (low < high) {

            // Partitioning index
            int pi = partition(arr, low, high);

            // Sort left part
            sort(arr, low, pi - 1);

            // Sort right part
            sort(arr, pi + 1, high);
        }
    }

    /*
     * Partition Method (Core of QuickSort)
     */
    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high]; // Last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {
                i++;

                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== QuickSort Demo ===");

        int[] data = {55, 10, 90, 30, 70, 20, 40};

        System.out.println(
                "Before Sorting: " +
                Arrays.toString(data)
        );

        sort(data, 0, data.length - 1);

        System.out.println(
                "After Sorting: " +
                Arrays.toString(data)
        );
    }
}