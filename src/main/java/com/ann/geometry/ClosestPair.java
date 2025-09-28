package com.ann.geometry;

import com.ann.util.Metrics;

import java.util.Arrays;
import java.util.Comparator;

public final class ClosestPair {
    private ClosestPair() {}

    public static double findClosestPair(Point[] points) {
        if (points == null || points.length < 2) return Double.POSITIVE_INFINITY;

        // сортируем копию по X
        Point[] pts = Arrays.copyOf(points, points.length);
        Metrics.incAllocations();
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));

        return closestRec(pts, 0, pts.length - 1);
    }

    private static double closestRec(Point[] pts, int left, int right) {
        Metrics.enterRecursion();
        try {
            int n = right - left + 1;
            if (n <= 3) {
                return bruteForce(pts, left, right);
            }

            int mid = left + (right - left) / 2;
            double midX = pts[mid].x;

            double dLeft = closestRec(pts, left, mid);
            double dRight = closestRec(pts, mid + 1, right);
            double d = Math.min(dLeft, dRight);

            // создаём полосу (strip)
            Point[] strip = new Point[n];
            Metrics.incAllocations();
            int cnt = 0;
            for (int i = left; i <= right; i++) {
                Metrics.incComparisons();
                if (Math.abs(pts[i].x - midX) < d) {
                    strip[cnt++] = pts[i];
                }
            }

            // сортируем по Y
            Arrays.sort(strip, 0, cnt, Comparator.comparingDouble(p -> p.y));

            // проверяем <=7 следующих точек для каждой точки
            for (int i = 0; i < cnt; i++) {
                for (int j = i + 1; j < cnt && (strip[j].y - strip[i].y) < d; j++) {
                    Metrics.incComparisons();
                    d = Math.min(d, dist(strip[i], strip[j]));
                }
            }

            return d;
        } finally {
            Metrics.exitRecursion();
        }
    }

    private static double bruteForce(Point[] pts, int left, int right) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                Metrics.incComparisons();
                min = Math.min(min, dist(pts[i], pts[j]));
            }
        }
        return min;
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
