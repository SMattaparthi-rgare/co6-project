import java.util.Scanner;

import greedy.ActivitySelection;
import greedy.DijkstraShortestPath;

import dp.KnapsackMemoization;
import dp.KnapsackTabulation;
import dp.LongestCommonSubsequence;
import dp.MatrixChainMultiplication;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n======================================");
            System.out.println("   ADVANCED OPTIMIZATION SUITE (AOAS)");
            System.out.println("======================================");

            System.out.println("1. Activity Selection (Greedy)");
            System.out.println("2. Dijkstra Shortest Path (Greedy)");
            System.out.println("3. 0/1 Knapsack (Memoization)");
            System.out.println("4. 0/1 Knapsack (Tabulation)");
            System.out.println("5. Longest Common Subsequence (DP)");
            System.out.println("6. Matrix Chain Multiplication (DP)");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Activity Selection ---");
                    ActivitySelection.run();
                    break;

                case 2:
                    System.out.println("\n--- Dijkstra Shortest Path ---");
                    DijkstraShortestPath.run();
                    break;

                case 3:
                    System.out.println("\n--- Knapsack (Memoization) ---");
                    KnapsackMemoization.run();
                    break;

                case 4:
                    System.out.println("\n--- Knapsack (Tabulation) ---");
                    KnapsackTabulation.run();
                    break;

                case 5:
                    System.out.println("\n--- Longest Common Subsequence ---");
                    LongestCommonSubsequence.run();
                    break;

                case 6:
                    System.out.println("\n--- Matrix Chain Multiplication ---");
                    MatrixChainMultiplication.run();
                    break;

                case 0:
                    System.out.println("Exiting AOAS... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}