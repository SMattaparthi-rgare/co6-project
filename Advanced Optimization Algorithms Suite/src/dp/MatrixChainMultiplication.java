package dp;

import java.util.Scanner;

public class MatrixChainMultiplication {

    public static void run() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of matrices: ");
        int n = sc.nextInt();

        int[] dims = new int[n + 1];

        System.out.println("Enter dimensions array (size " + (n + 1) + "):");

        for (int i = 0; i <= n; i++) {
            dims[i] = sc.nextInt();
        }

        int[][] dp = new int[n][n];

        // dp[i][j] = minimum cost to multiply matrices i to j

        for (int len = 2; len < n; len++) {

            for (int i = 0; i < n - len; i++) {

                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i + 1; k < j; k++) {

                    int cost = dp[i][k]
                             + dp[k][j]
                             + dims[i] * dims[k] * dims[j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        System.out.println("\nMinimum multiplication cost: " + dp[0][n - 1]);
    }
}