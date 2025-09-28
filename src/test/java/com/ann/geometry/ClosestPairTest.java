package com.ann.geometry;

import com.ann.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ClosestPairTest {

    @Test
    void testSimpleCase() {
        Point[] pts = {
                new Point(0, 0),
                new Point(3, 4),
                new Point(7, 7),
                new Point(1, 1)
        };
        Metrics.reset();
        double d = ClosestPair.findClosestPair(pts);
        assertEquals(Math.sqrt(2), d, 1e-9);
    }

    @Test
    void testRandomPointsVsBruteForce() {
        Random rnd = new Random(123);
        for (int t = 0; t < 20; t++) {
            int n = rnd.nextInt(100) + 2;
            Point[] pts = new Point[n];
            for (int i = 0; i < n; i++) {
                pts[i] = new Point(rnd.nextDouble() * 1000, rnd.nextDouble() * 1000);
            }

            // brute force O(n^2)
            double bf = bruteForce(pts);

            Metrics.reset();
            double fast = ClosestPair.findClosestPair(pts);

            assertEquals(bf, fast, 1e-9);
        }
    }

    private double bruteForce(Point[] pts) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i + 1; j < pts.length; j++) {
                double dx = pts[i].x - pts[j].x;
                double dy = pts[i].y - pts[j].y;
                double d = Math.sqrt(dx * dx + dy * dy);
                if (d < min) min = d;
            }
        }
        return min;
    }
}
