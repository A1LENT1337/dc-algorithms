package com.ann.cli;

import com.ann.sort.MergeSort;
import com.ann.sort.QuickSort;
import com.ann.select.DeterministicSelect;
import com.ann.geometry.ClosestPair;
import com.ann.geometry.Point;
import com.ann.util.Metrics;

import java.util.Arrays;
import java.util.Random;

/*
 * cli to launch algorithms.
 * Examples:
 *   java -cp target/classes com.ann.cli.Main mergesort 10000
 *   java -cp target/classes com.ann.cli.Main quicksort 5000
 *   java -cp target/classes com.ann.cli.Main select 10000 1234
 *   java -cp target/classes com.ann.cli.Main closest 1000
 */
public class Main {
    private static final Random rnd = new Random(42);

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage:");
            System.out.println("  mergesort N");
            System.out.println("  quicksort N");
            System.out.println("  select N k");
            System.out.println("  closest N");
            return;
        }

        String algo = args[0].toLowerCase();
        int n = Integer.parseInt(args[1]);

        switch (algo) {
            case "mergesort" -> runMergeSort(n);
            case "quicksort" -> runQuickSort(n);
            case "select" -> {
                if (args.length < 3) {
                    System.out.println("Usage: select N k");
                    return;
                }
                int k = Integer.parseInt(args[2]);
                runSelect(n, k);
            }
            case "closest" -> runClosest(n);
            default -> System.out.println("Unknown algorithm: " + algo);
        }
    }

    private static void runMergeSort(int n) {
        int[] arr = randomArray(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        MergeSort.sort(arr);
        long t1 = System.nanoTime();
        System.out.printf("MergeSort done (n=%d) time=%.3f ms comps=%d alloc=%d depth=%d%n",
                n, (t1 - t0) / 1e6, Metrics.comparisons, Metrics.allocations, Metrics.maxRecursionDepth);
    }

    private static void runQuickSort(int n) {
        int[] arr = randomArray(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        QuickSort.sort(arr);
        long t1 = System.nanoTime();
        System.out.printf("QuickSort done (n=%d) time=%.3f ms comps=%d alloc=%d depth=%d%n",
                n, (t1 - t0) / 1e6, Metrics.comparisons, Metrics.allocations, Metrics.maxRecursionDepth);
    }

    private static void runSelect(int n, int k) {
        int[] arr = randomArray(n);
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        Metrics.reset();
        long t0 = System.nanoTime();
        int val = DeterministicSelect.selectKth(arr, k);
        long t1 = System.nanoTime();

        System.out.printf("Select done (n=%d, k=%d) value=%d expected=%d time=%.3f ms comps=%d depth=%d%n",
                n, k, val, copy[k], (t1 - t0) / 1e6, Metrics.comparisons, Metrics.maxRecursionDepth);
    }

    private static void runClosest(int n) {
        Point[] pts = randomPoints(n);
        Metrics.reset();
        long t0 = System.nanoTime();
        double d = ClosestPair.findClosestPair(pts);
        long t1 = System.nanoTime();
        System.out.printf("ClosestPair done (n=%d) dist=%.3f time=%.3f ms comps=%d alloc=%d depth=%d%n",
                n, d, (t1 - t0) / 1e6, Metrics.comparisons, Metrics.allocations, Metrics.maxRecursionDepth);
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
