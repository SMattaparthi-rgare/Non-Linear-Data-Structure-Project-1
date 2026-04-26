package divideconquer;

import java.util.Arrays;

public class RegionalProcessor {

    /*
     * Divide and Conquer:
     * Find Maximum Emergency Severity
     */
    public int findMaxSeverity(int[] severity, int left, int right) {

        // Base Case
        if (left == right) {
            return severity[left];
        }

        // Divide
        int mid = (left + right) / 2;

        // Conquer
        int leftMax =
                findMaxSeverity(severity, left, mid);

        int rightMax =
                findMaxSeverity(severity, mid + 1, right);

        // Combine
        return Math.max(leftMax, rightMax);
    }

    /*
     * Merge Sort for Regional Priorities
     */
    public void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            // Divide
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Conquer + Combine
            merge(arr, left, mid, right);
        }
    }

    /*
     * Merge Method
     */
    private void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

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

        System.out.println("=== Regional Processor Demo ===");

        int[] severity = {45, 78, 23, 95, 67, 88};

        int max =
                findMaxSeverity(
                        severity,
                        0,
                        severity.length - 1
                );

        System.out.println(
                "Maximum Emergency Severity: " + max
        );

        int[] priorities = {40, 10, 70, 20, 90, 30};

        mergeSort(
                priorities,
                0,
                priorities.length - 1
        );

        System.out.println(
                "Sorted Regional Priorities: " +
                Arrays.toString(priorities)
        );
    }
}