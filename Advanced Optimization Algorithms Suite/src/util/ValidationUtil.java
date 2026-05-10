package util;

public class ValidationUtil {

    // Check if a number is positive
    public static boolean isPositive(int value) {
        return value > 0;
    }

    // Check if index is within bounds
    public static boolean isValidIndex(int index, int size) {
        return index >= 0 && index < size;
    }

    // Validate capacity for knapsack
    public static boolean isValidCapacity(int capacity) {
        return capacity > 0 && capacity <= 100000;
    }

    // Validate weight/value inputs
    public static boolean isValidWeightOrValue(int value) {
        return value >= 0;
    }

    // Validate graph vertex
    public static boolean isValidVertex(int v, int vertices) {
        return v >= 0 && v < vertices;
    }

    // Validate edge weight (for Dijkstra)
    public static boolean isValidWeight(int w) {
        return w >= 0; // Dijkstra assumes non-negative weights
    }

    // Validate string input (for LCS)
    public static boolean isValidString(String s) {
        return s != null && !s.trim().isEmpty();
    }

    // Validate matrix chain dimensions
    public static boolean isValidDimensionArray(int[] dims) {
        if (dims == null || dims.length < 2) return false;

        for (int d : dims) {
            if (d <= 0) return false;
        }
        return true;
    }

    // Generic range validation
    public static boolean inRange(int value, int min, int max) {
        return value >= min && value <= max;
    }
}