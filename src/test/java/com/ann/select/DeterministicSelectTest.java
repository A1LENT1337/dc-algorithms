package com.ann.select;

import com.ann.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class DeterministicSelectTest {

    @Test
    void testRandomTrialsCompareWithSort() {
        Random rnd = new Random(99);
        for (int t = 0; t < 100; t++) {
            int n = 1 + rnd.nextInt(500); // 1..500
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10000) - 5000;
            int k = rnd.nextInt(n);

            int[] copy = Arrays.copyOf(a, a.length);
            Arrays.sort(copy);

            Metrics.reset();
            int val = DeterministicSelect.selectKth(a, k);

            assertEquals(copy[k], val, "Mismatch on trial " + t + " n=" + n + " k=" + k);
        }
    }

    @Test
    void testEdgeCasesSmallArrays() {
        int[] a = {5};
        Metrics.reset();
        assertEquals(5, DeterministicSelect.selectKth(Arrays.copyOf(a, a.length), 0));

        int[] b = {2, 1};
        Metrics.reset();
        assertEquals(2, DeterministicSelect.selectKth(Arrays.copyOf(b, b.length), 1));
        assertEquals(1, DeterministicSelect.selectKth(Arrays.copyOf(b, b.length), 0));
    }

    @Test
    void testDuplicates() {
        int[] a = new int[50];
        for (int i = 0; i < a.length; i++) a[i] = 7; // все одинаковые
        Metrics.reset();
        assertEquals(7, DeterministicSelect.selectKth(Arrays.copyOf(a, a.length), 0));
        assertEquals(7, DeterministicSelect.selectKth(Arrays.copyOf(a, a.length), 25));
        assertEquals(7, DeterministicSelect.selectKth(Arrays.copyOf(a, a.length), 49));
    }
}
