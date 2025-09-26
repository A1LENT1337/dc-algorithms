package com.ann.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MetricsTest {
    @Test
    void testMetricsCounting() {
        Metrics.reset();
        Metrics.incComparisons();
        Metrics.incAllocations();
        Metrics.enterRecursion();
        Metrics.exitRecursion();

        assertEquals(1, Metrics.comparisons);
        assertEquals(1, Metrics.allocations);
        assertTrue(Metrics.maxRecursionDepth >= 1);
    }
}
