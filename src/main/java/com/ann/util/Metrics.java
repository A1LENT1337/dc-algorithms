package com.ann.util;

public class Metrics {
    public static long comparisons = 0;
    public static long allocations = 0;
    public static int maxRecursionDepth = 0;

    private static final ThreadLocal<Integer> currentDepth = ThreadLocal.withInitial(() -> 0);

    public static void reset() {
        comparisons = 0;
        allocations = 0;
        maxRecursionDepth = 0;
        currentDepth.set(0);
    }

    public static void incComparisons() {
        comparisons++;
    }

    public static void incAllocations() {
        allocations++;
    }

    public static void enterRecursion() {
        int depth = currentDepth.get() + 1;
        currentDepth.set(depth);
        if (depth > maxRecursionDepth) {
            maxRecursionDepth = depth;
        }
    }

    public static void exitRecursion() {
        int depth = currentDepth.get() - 1;
        currentDepth.set(Math.max(depth, 0));
    }
}
