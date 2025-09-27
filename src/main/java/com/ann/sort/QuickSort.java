package com.ann.sort;

import com.ann.util.Metrics;

import java.util.Random;

public final class QuickSort {
    private QuickSort() {}

    private static final Random RNG = new Random(42);

    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        sort(arr, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int low, int high) {
        // внешнее вхождение рекурсии
        Metrics.enterRecursion();
        try {
            while (low < high) {
                // рандомизируем опорный элемент: swap случайного элемента с последним
                int pivotPos = low + RNG.nextInt(high - low + 1);
                swap(arr, pivotPos, high);
                // partition по схеме Lomuto, возвращает индекс опоры
                int p = partition(arr, low, high);

                // рекурсивно на меньшую часть, итеративно на большую
                int leftSize = p - 1 - low + 1;   // p-1 - low + 1 = p - low
                int rightSize = high - (p + 1) + 1; // high - p

                if (leftSize < rightSize) {
                    // рекурсия на левую (меньшую) часть
                    sort(arr, low, p - 1);
                    // итеративная обработка правой
                    low = p + 1;
                } else {
                    // рекурсия на правую (меньшую) часть
                    sort(arr, p + 1, high);
                    // итеративная обработка левой
                    high = p - 1;
                }
            }
        } finally {
            Metrics.exitRecursion();
        }
    }

    // Lomuto partition
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j <= high - 1; j++) {
            Metrics.incComparisons(); // сравнение arr[j] <= pivot
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        if (i == j) return;
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
