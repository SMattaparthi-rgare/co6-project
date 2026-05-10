package util;

public class OutputPrinter {

    // Print a section header
    public static void printHeader(String title) {
        System.out.println("\n======================================");
        System.out.println("   " + title.toUpperCase());
        System.out.println("======================================");
    }

    // Print a normal message
    public static void print(String message) {
        System.out.println(message);
    }

    // Print key-value pair
    public static void printKV(String key, Object value) {
        System.out.println(key + ": " + value);
    }

    // Print separator line
    public static void printSeparator() {
        System.out.println("--------------------------------------");
    }

    // Print array (1D)
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    // Print 2D DP table (useful for Knapsack, LCS, MCM)
    public static void printMatrix(int[][] matrix) {

        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    // Print algorithm result block
    public static void printResult(String algorithm, Object result) {
        System.out.println("\n>>> " + algorithm + " Result: " + result);
    }
}