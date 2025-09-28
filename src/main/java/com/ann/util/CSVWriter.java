package com.ann.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CSVWriter implements AutoCloseable { 
    private final PrintWriter writer;

    public CSVWriter(String filename) throws IOException {
        writer = new PrintWriter(new FileWriter(filename, true)); // append mode
    }

    public void writeHeader() {
        writer.println("n,time_ns,comparisons,allocations,maxRecursionDepth");
        writer.flush();
    }

    public void writeRow(int n, long timeNs) {
        writer.printf("%d,%d,%d,%d,%d%n",
                n,
                timeNs,
                Metrics.comparisons,
                Metrics.allocations,
                Metrics.maxRecursionDepth);
        writer.flush();
    }

    @Override
    public void close() {
        writer.close();
    }
}
