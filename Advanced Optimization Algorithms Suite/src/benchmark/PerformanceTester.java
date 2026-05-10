package benchmark;

import dp.KnapsackMemoization;
import dp.KnapsackTabulation;

public class PerformanceTester {

    // Measure execution time in nanoseconds
    private static long startTime;

    public static void start() {
        startTime = System.nanoTime();
    }

    public static void end(String algorithmName) {
        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        System.out.println("\n======================================");
        System.out.println(" PERFORMANCE RESULT");
        System.out.println("======================================");
        System.out.println("Algorithm: " + algorithmName);
        System.out.println("Time Taken: " + duration + " ns");
        System.out.println("Time Taken: " + (duration / 1_000_000.0) + " ms");
        System.out.println("======================================\n");
    }

    // Example benchmark runner for Knapsack comparison
    public static void runKnapsackComparison() {

        System.out.println("\n--- Knapsack Performance Comparison ---");

        // Memoization test
        start();
        KnapsackMemoization.run();
        end("Knapsack Memoization (Top-Down DP)");

        // Tabulation test
        start();
        KnapsackTabulation.run();
        end("Knapsack Tabulation (Bottom-Up DP)");
    }
}