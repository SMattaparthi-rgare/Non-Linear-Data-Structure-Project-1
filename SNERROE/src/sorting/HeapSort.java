package sorting;

import java.util.Arrays;

public class HeapSort {

    /*
     * Main HeapSort Method
     */
    public void sort(int[] arr) {

        int n = arr.length;

        // Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extract elements one by one
        for (int i = n - 1; i > 0; i--) {

            // Move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Heapify reduced heap
            heapify(arr, i, 0);
        }
    }

    /*
     * Heapify Subtree
     */
    private void heapify(int[] arr, int n, int i) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // Check left child
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // Check right child
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // If largest is not root
        if (largest != i) {

            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            // Recursively heapify affected subtree
            heapify(arr, n, largest);
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== HeapSort Demo ===");

        int[] data = {45, 12, 78, 23, 56, 90, 34};

        System.out.println("Before Sorting: " + Arrays.toString(data));

        sort(data);

        System.out.println("After Sorting: " + Arrays.toString(data));
    }
}