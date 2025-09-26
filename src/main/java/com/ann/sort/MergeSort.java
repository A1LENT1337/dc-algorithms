package com.ann.sort;

import com.ann.util.Metrics;

public final class MergeSort {
    private MergeSort() {}

    // Порог для перехода на insertion sort (настраивай: 7-16)
    private static final int INSERTION_SORT_CUTOFF = 16;

    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        // Создаём один буфер на весь массив — считаем это одной аллокацией
        Metrics.incAllocations();
        int[] buf = new int[arr.length];
        sort(arr, buf, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int[] buf, int left, int right) {
        // отслеживаем глубину рекурсии через Metrics.enter/exit
        Metrics.enterRecursion();
        try {
            int n = right - left + 1;
            if (n <= INSERTION_SORT_CUTOFF) {
                insertionSort(arr, left, right);
                return;
            }

            int mid = left + ((right - left) >> 1);
            sort(arr, buf, left, mid);
            sort(arr, buf, mid + 1, right);

            // Если две половины уже последовательны — пропускаем merge (экономит время)
            Metrics.incComparisons();
            if (arr[mid] <= arr[mid + 1]) {
                return;
            }

            merge(arr, buf, left, mid, right);
        } finally {
            Metrics.exitRecursion();
        }
    }

    private static void merge(int[] arr, int[] buf, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            Metrics.incComparisons(); // сравнение элементов
            if (arr[i] <= arr[j]) {
                buf[k++] = arr[i++];
            } else {
                buf[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            buf[k++] = arr[i++];
        }
        while (j <= right) {
            buf[k++] = arr[j++];
        }
        // копируем обратно в исходный массив
        for (k = left; k <= right; k++) {
            arr[k] = buf[k];
        }
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            // Считаем сравнения key vs arr[j]
            while (j >= left) {
                Metrics.incComparisons();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }
}
