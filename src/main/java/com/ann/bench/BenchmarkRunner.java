package com.ann.bench;

import com.ann.sort.MergeSort;
import com.ann.sort.QuickSort;
import com.ann.select.DeterministicSelect;
import com.ann.geometry.ClosestPair;
import com.ann.geometry.Point;
import com.ann.util.Metrics;
import com.ann.util.CSVWriter;

import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    private static final int[] SIZES = {1000, 2000, 5000, 10000, 20000, 50000};
    private static final Random rnd = new Random(42);

    public static void main(String[] args) throws IOException {
        try (CSVWriter writer = new CSVWriter("benchmark_results.csv")) {
            writer.writeHeader();

            for (int n : SIZES) {
                benchmarkMergeSort(writer, n);
                benchmarkQuickSort(writer, n);
                benchmarkSelect(writer, n);
                benchmarkClosestPair(writer, n);
            }
        }
        System.out.println("✅ Benchmark finished. Results saved to benchmark_results.csv");
    }

    private static void benchmarkMergeSort(CSVWriter writer, int n) {
        int[] arr = randomArray(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        MergeSort.sort(arr);
        long t1 = System.nanoTime();
        writer.writeRow(n, t1 - t0);
    }

    private static void benchmarkQuickSort(CSVWriter writer, int n) {
        int[] arr = randomArray(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        QuickSort.sort(arr);
        long t1 = System.nanoTime();
        writer.writeRow(n, t1 - t0);
    }

    private static void benchmarkSelect(CSVWriter writer, int n) {
        int[] arr = randomArray(n);
        int k = n / 2; // ищем медиану
        Metrics.reset();
        long t0 = System.nanoTime();
        int val = DeterministicSelect.selectKth(Arrays.copyOf(arr, arr.length), k);
        long t1 = System.nanoTime();
        // sanity check
        Arrays.sort(arr);
        if (val != arr[k]) throw new AssertionError("Select gave wrong result");
        writer.writeRow(n, t1 - t0);
    }

    private static void benchmarkClosestPair(CSVWriter writer, int n) {
        Point[] pts = randomPoints(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        double d = ClosestPair.findClosestPair(pts);
        long t1 = System.nanoTime();
        if (d <= 0) throw new AssertionError("Distance must be > 0");
        writer.writeRow(n, t1 - t0);
    }

    private static int[] randomArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt();
        return a;
    }

    private static Point[] randomPoints(int n) {
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            pts[i] = new Point(rnd.nextDouble() * 10000, rnd.nextDouble() * 10000);
        }
        return pts;
    }
}
