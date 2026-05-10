package dp;

import java.util.Scanner;

public class KnapsackTabulation {

    public static void run() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        int[] values = new int[n];

        System.out.println("Enter weight and value for each item:");

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            values[i] = sc.nextInt();
        }

        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();

        int[][] dp = new int[n + 1][W + 1];

        // Build DP table bottom-up
        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= W; w++) {

                // Not taking the item
                int notTake = dp[i - 1][w];

                // Taking the item (if possible)
                int take = 0;

                if (weights[i - 1] <= w) {
                    take = values[i - 1] + dp[i - 1][w - weights[i - 1]];
                }

                dp[i][w] = Math.max(take, notTake);
            }
        }

        System.out.println("\nDP Table:");

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                System.out.print(dp[i][w] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nMaximum Profit (Tabulation): " + dp[n][W]);
    }
}