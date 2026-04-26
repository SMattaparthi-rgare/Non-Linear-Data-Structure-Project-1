package sorting;

import java.util.Arrays;

public class MergeSort {

    /*
     * Main Merge Sort Method
     */
    public void sort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            // Divide
            sort(arr, left, mid);
            sort(arr, mid + 1, right);

            // Conquer + Combine
            merge(arr, left, mid, right);
        }
    }

    /*
     * Merge Two Sorted Halves
     */
    private void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data to temp arrays
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        // Merge process
        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        // Remaining elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Merge Sort Demo ===");

        int[] data = {50, 10, 90, 30, 70, 20, 40};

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