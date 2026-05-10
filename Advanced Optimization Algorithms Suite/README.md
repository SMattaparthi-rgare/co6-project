# Advanced Optimization Algorithms Suite (AOAS)

## Overview

The Advanced Optimization Algorithms Suite (AOAS) is a Java-based academic project
that demonstrates the implementation and evaluation of classical optimization algorithms
using:

- Greedy Strategies
- Dynamic Programming
  - Memoization (Top-Down)
  - Tabulation (Bottom-Up)

The project solves real-world optimization problems and compares algorithmic approaches
based on:
- efficiency,
- optimality,
- overlapping subproblems,
- and optimal substructure properties.

---

# Algorithms Implemented

## Greedy Algorithms

### 1. Activity Selection
Selects the maximum number of non-overlapping activities using a greedy scheduling strategy.

### 2. Dijkstra Shortest Path
Computes shortest paths from a source vertex using:
- Priority Queue
- Min Heap
- Adjacency List Graph

---

## Dynamic Programming Algorithms

### 3. 0/1 Knapsack (Memoization)
Top-down recursive dynamic programming with caching.

### 4. 0/1 Knapsack (Tabulation)
Bottom-up iterative dynamic programming.

### 5. Longest Common Subsequence (LCS)
Finds the longest subsequence common between two strings.

### 6. Matrix Chain Multiplication (MCM)
Determines the optimal matrix multiplication order minimizing scalar operations.

---

# Project Structure

AOAS_Project/
│
├── src/
│   ├── Main.java
│   │
│   ├── greedy/
│   │   ├── ActivitySelection.java
│   │   └── DijkstraShortestPath.java
│   │
│   ├── dp/
│   │   ├── KnapsackMemoization.java
│   │   ├── KnapsackTabulation.java
│   │   ├── LongestCommonSubsequence.java
│   │   └── MatrixChainMultiplication.java
│   │
│   ├── model/
│   │   ├── Activity.java
│   │   ├── Edge.java
│   │   └── Item.java
│   │
│   ├── util/
│   │   ├── InputReader.java
│   │   ├── OutputPrinter.java
│   │   └── ValidationUtil.java
│   │
│   └── benchmark/
│       └── PerformanceTester.java
│
├── data/
│   ├── activities.txt
│   ├── graph.txt
│   ├── knapsack.txt
│   ├── strings.txt
│   └── matrices.txt
│
├── outputs/
│   ├── activity_output.txt
│   ├── dijkstra_output.txt
│   ├── knapsack_output.txt
│   ├── lcs_output.txt
│   └── mcm_output.txt
│
├── docs/
│   ├── PROJECT_SPEC.md
│   ├── ALGORITHM_ANALYSIS.md
│   └── README.md
│
└── run.sh / run.bat

---

# Technologies Used

| Component | Technology |
|-----------|------------|
| Programming Language | Java |
| IDE | IntelliJ IDEA / Eclipse / VS Code |
| Algorithms | Greedy & Dynamic Programming |
| Data Structures | Arrays, Lists, PriorityQueue |
| Benchmarking | System.nanoTime() |

---

# How to Run the Project

## Step 1: Compile the Project

```bash
javac Main.java

Program Menu

When executed, the project displays:

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================

1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Input Files
File	            Description
activities.txt	Activity scheduling dataset
graph.txt	Weighted graph input
knapsack.txt	Item weights and values
strings.txt	String inputs for LCS
matrices.txt	Matrix dimension arrays

Output Files

File	                Description
activity_output.txt	Greedy activity scheduling result
dijkstra_output.txt	Shortest path output
knapsack_output.txt	DP optimization result
lcs_output.txt	Longest common subsequence result
mcm_output.txt	Matrix multiplication optimization

Complexity Analysis

Algorithm	          Time Complexity	Space Complexity
Activity Selection	    O(n log n)	      O(1)
Dijkstra	            O((V + E) log V)	O(V + E)
Knapsack Memoization	O(n × W)	        O(n × W)
Knapsack Tabulation	    O(n × W)	      O(n × W)
LCS	                    O(m × n)	      O(m × n)
MCM	                       O(n³)	      O(n²)


Sample Input /Ouput Screen:

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 1

--- Activity Selection ---
Enter number of activities: 6
Enter start time and finish time for each activity:
1 3
2 5
0 6
5 7
8 9
5 9

Selected Activities:
Activity 0 (Start: 1, Finish: 3)
Activity 3 (Start: 5, Finish: 7)
Activity 4 (Start: 8, Finish: 9)

Total Selected Activities: 3

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 2

--- Dijkstra Shortest Path ---
Enter number of vertices: 5
Enter number of edges: 6
Enter edges (source destination weight):
0 1 4
0 2 3
1 2 1
1 3 2
2 3 4
3 4 2
Enter source vertex: 0

Shortest distances from source 0:
Vertex 0 -> Distance: 0
Vertex 1 -> Distance: 4
Vertex 2 -> Distance: 3
Vertex 3 -> Distance: 6
Vertex 4 -> Distance: 8

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 3

--- Knapsack (Memoization) ---
Enter number of items: 4
Enter weight and value for each item:
1 1
3 4
4 5
5 7
Enter knapsack capacity: 7

Maximum Profit (Memoization): 9

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 4

--- Knapsack (Tabulation) ---
Enter number of items: 4
Enter weight and value for each item:
1 1
3 4
4 5
5 7
Enter knapsack capacity: 7

DP Table:
0       0       0       0       0       0       0       0
0       1       1       1       1       1       1       1
0       1       1       4       5       5       5       5
0       1       1       4       5       6       6       9
0       1       1       4       5       7       8       9

Maximum Profit (Tabulation): 9

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 5

--- Longest Common Subsequence ---
Enter first string: AGGTAB
Enter second string: GXTXAYB

DP Table:
0 0 0 0 0 0 0 0 
0 0 0 0 0 1 1 1 
0 1 1 1 1 1 1 1 
0 1 1 1 1 1 1 1 
0 1 1 2 2 2 2 2 
0 1 1 2 2 3 3 3 
0 1 1 2 2 3 3 4 

Length of Longest Common Subsequence: 4
LCS String: GTAB

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 6

--- Matrix Chain Multiplication ---
Enter number of matrices: 4
Enter dimensions array (size 5):
10 20 30 40 30

Minimum multiplication cost: 18000

======================================
   ADVANCED OPTIMIZATION SUITE (AOAS)
======================================
1. Activity Selection (Greedy)
2. Dijkstra Shortest Path (Greedy)
3. 0/1 Knapsack (Memoization)
4. 0/1 Knapsack (Tabulation)
5. Longest Common Subsequence (DP)
6. Matrix Chain Multiplication (DP)
0. Exit

Enter your choice: 0
Exiting AOAS... Goodbye!


==================================================================

Key Concepts Demonstrated

Greedy Strategy
Greedy Choice Property
Local optimal decisions

Dynamic Programming
Optimal Substructure
Overlapping Subproblems
Memoization
Tabulation


Real-World Applications
Algorithm	        Applications
Activity Selection	Scheduling systems
Dijkstra	        GPS & Network Routing
Knapsack	        Resource Allocation
LCS	                DNA Matching & Git Diff
MCM	                Scientific Computing


Benchmarking

The project includes:

execution time measurement,
performance comparison,
algorithm efficiency evaluation.

Implemented using:
System.nanoTime()


Advantages of the Project
Modular architecture
Academic + practical relevance
Demonstrates multiple optimization paradigms
Extensible design
Suitable for learning and interviews



Future Enhancements
GUI visualization
Large dataset benchmarking
Parallel optimization algorithms
Advanced graph algorithms
AI-based optimization techniques


Conclusion

The AOAS project successfully demonstrates how Greedy Algorithms
and Dynamic Programming can solve complex optimization problems efficiently.

The project highlights:
algorithmic trade-offs,
efficiency analysis,
optimal problem-solving strategies,
and practical real-world applications.

This project provides a strong foundation for:
advanced algorithm studies,
competitive programming,
optimization research,
and software engineering interviews.