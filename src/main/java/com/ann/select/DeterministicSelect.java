package com.ann.select;

import com.ann.util.Metrics;

public final class DeterministicSelect {
    private DeterministicSelect() {}

    // Public API: returns the k-th smallest (0-based) element in arr
    public static int selectKth(int[] arr, int k) {
        if (arr == null) throw new IllegalArgumentException("arr == null");
        if (k < 0 || k >= arr.length) throw new IllegalArgumentException("k out of bounds");
        return select(arr, 0, arr.length - 1, k);
    }

    // Core select: returns the k-th (0-based) smallest value in arr[low..high]
    private static int select(int[] arr, int low, int high, int k) {
        Metrics.enterRecursion();
        try {
            int n = high - low + 1;
            if (n <= 0) throw new IllegalArgumentException("empty segment");

            // Small segments: use insertion sort and return directly
            if (n <= 5) {
                insertionSort(arr, low, high);
                return arr[low + k];
            }

            // Split into groups of 5, sort each group with insertion sort, and collect medians at the front
            int numMedians = 0;
            for (int i = low; i <= high; i += 5) {
                int subL = i;
                int subR = Math.min(i + 4, high);
                insertionSort(arr, subL, subR);
                int medianIndex = subL + (subR - subL) / 2;
                swap(arr, low + numMedians, medianIndex);
                numMedians++;
            }

            // Recursively on the medians: find the median of medians (value)
            int medOfMed = select(arr, low, low + numMedians - 1, numMedians / 2);

            // Find the index of this pivot value in the current segment (low..high) and move it to the end
            int pivotIdx = -1;
            for (int i = low; i <= high; i++) {
                Metrics.incComparisons();
                if (arr[i] == medOfMed) {
                    pivotIdx = i;
                    break;
                }
            }
            if (pivotIdx == -1) pivotIdx = high; // just in case
            swap(arr, pivotIdx, high);

            // Partition (Lomuto) — return pivot position
            int pos = partition(arr, low, high);
            int leftCount = pos - low; // number of elements on the left of pivot

            if (k == leftCount) {
                return arr[pos]; // found it
            } else if (k < leftCount) {
                return select(arr, low, pos - 1, k);
            } else {
                // k > leftCount
                return select(arr, pos + 1, high, k - leftCount - 1);
            }
        } finally {
            Metrics.exitRecursion();
        }
    }

    // Lomuto partition, returns pivot index
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j <= high - 1; j++) {
            Metrics.incComparisons(); // check arr[j] <= pivot
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // Insertion sort on [left..right] inclusive
    private static void insertionSort(int[] a, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= left) {
                Metrics.incComparisons();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }

    private static void swap(int[] a, int i, int j) {
        if (i == j) return;
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
