package dp;

import java.util.Scanner;

public class KnapsackMemoization {

    static int[][] dp;
    static int[] weights;
    static int[] values;
    static int n, capacity;

    public static void run() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        n = sc.nextInt();

        weights = new int[n];
        values = new int[n];

        System.out.println("Enter weight and value for each item:");

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            values[i] = sc.nextInt();
        }

        System.out.print("Enter knapsack capacity: ");
        capacity = sc.nextInt();

        dp = new int[n][capacity + 1];

        // Initialize with -1 (uncomputed state)
        for (int i = 0; i < n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = -1;
            }
        }

        int result = knapsack(n - 1, capacity);

        System.out.println("\nMaximum Profit (Memoization): " + result);
    }

    private static int knapsack(int index, int remainingWeight) {

        // Base case
        if (index < 0 || remainingWeight <= 0) {
            return 0;
        }

        // If already computed
        if (dp[index][remainingWeight] != -1) {
            return dp[index][remainingWeight];
        }

        // Option 1: Do not take item
        int notTake = knapsack(index - 1, remainingWeight);

        // Option 2: Take item (if possible)
        int take = 0;

        if (weights[index] <= remainingWeight) {
            take = values[index] + knapsack(index - 1, remainingWeight - weights[index]);
        }

        // Store result in DP table
        dp[index][remainingWeight] = Math.max(take, notTake);

        return dp[index][remainingWeight];
    }
}