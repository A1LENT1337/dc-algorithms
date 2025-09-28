package com.ann.sort;

import com.ann.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {

    @Test
    void testRandomArrays() {
        Random rnd = new Random(42);
        for (int t = 0; t < 50; t++) {
            int n = rnd.nextInt(200) + 1;
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(1000) - 500;
            int[] copy = Arrays.copyOf(a, a.length);

            Metrics.reset();
            MergeSort.sort(a);

            Arrays.sort(copy);
            assertArrayEquals(copy, a);
            // проверка что глубина корректно считаемая (>=1 для n>0)
            assertTrue(Metrics.maxRecursionDepth >= 1 || n <= 1);
        }
    }

    @Test
    void testSortedArray() {
        int[] a = new int[100];
        for (int i = 0; i < a.length; i++) a[i] = i;
        int[] copy = Arrays.copyOf(a, a.length);

        Metrics.reset();
        MergeSort.sort(a);

        assertArrayEquals(copy, a);
    }

    @Test
    void testReverseArray() {
        int[] a = new int[100];
        for (int i = 0; i < a.length; i++) a[i] = 100 - i;
        int[] copy = Arrays.copyOf(a, a.length);
        Arrays.sort(copy);

        Metrics.reset();
        MergeSort.sort(a);

        assertArrayEquals(copy, a);
    }

    @Test
    void testSmallAndDuplicates() {
        int[] a = {5, 1, 2, 5, 3, 5, 5, 0};
        int[] copy = Arrays.copyOf(a, a.length);
        Arrays.sort(copy);

        Metrics.reset();
        MergeSort.sort(a);

        assertArrayEquals(copy, a);
    }
}
