# ALGORITHM ANALYSIS REPORT
## Advanced Optimization Algorithms Suite (AOAS)

---

# 1. Introduction

This report presents the analytical study of Greedy Algorithms and Dynamic Programming
techniques implemented in the AOAS project.

The implemented algorithms are evaluated based on:

- Time Complexity
- Space Complexity
- Optimality
- Efficiency
- Real-world applicability

The report also explains why each algorithmic paradigm is appropriate for the corresponding problem.

---

# 2. Greedy Algorithms Analysis

Greedy algorithms make locally optimal decisions at each step in the hope of achieving a globally optimal solution.

---

# 2.1 Activity Selection Problem

## Problem Description

Given multiple activities with start and finish times,
select the maximum number of non-overlapping activities.

---

## Algorithm Used

Greedy Strategy:
1. Sort activities by finish time.
2. Select activity with earliest finish time.
3. Continue selecting compatible activities.

---

## Why Greedy Works

### Greedy Choice Property

Choosing the earliest finishing activity leaves maximum time for future activities.

### Optimal Substructure

After selecting one activity, the remaining problem becomes an independent subproblem.

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O(n log n) |
| Space Complexity | O(1) |

Sorting dominates runtime.

---

## Advantages

- Simple implementation
- Fast execution
- Optimal solution guaranteed

---

## Real-world Applications

- Meeting room scheduling
- CPU process scheduling
- Event planning

---

# 2.2 Dijkstra Shortest Path Algorithm

## Problem Description

Find the shortest distance from a source node to all other nodes in a weighted graph.

---

## Algorithm Used

Greedy + Priority Queue (Min Heap)

---

## Why Greedy Works

At every step, the algorithm selects the node with the smallest known distance.

This ensures that:
- shortest paths are finalized incrementally,
- and no shorter alternative will appear later.

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O((V + E) log V) |
| Space Complexity | O(V + E) |

Where:
- V = number of vertices
- E = number of edges

---

## Advantages

- Efficient for sparse graphs
- Widely used in routing systems
- Works well with adjacency lists

---

## Limitations

- Cannot handle negative edge weights

---

## Real-world Applications

- GPS navigation
- Network routing
- Logistics optimization

---

# 3. Dynamic Programming Analysis

Dynamic Programming solves complex problems by:
1. Breaking them into subproblems
2. Solving subproblems once
3. Reusing stored results

DP is effective when:
- overlapping subproblems exist,
- and optimal substructure is present.

---

# 3.1 0/1 Knapsack Problem

## Problem Description

Select items to maximize value without exceeding weight capacity.

---

# 3.1.1 Memoization Approach

## Strategy

Top-down recursive solution with caching.

---

## Why DP Works

### Overlapping Subproblems

Same item-capacity combinations recur repeatedly.

### Optimal Substructure

Optimal solution depends on:
- taking item
- not taking item

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O(n × W) |
| Space Complexity | O(n × W) |

Where:
- n = number of items
- W = knapsack capacity

---

## Advantages

- Easier recursive implementation
- Avoids unnecessary computation

---

## Disadvantages

- Recursion overhead
- Stack memory usage

---

# 3.1.2 Tabulation Approach

## Strategy

Bottom-up iterative DP table construction.

---

## Advantages

- Faster execution
- No recursion overhead
- Better cache performance

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O(n × W) |
| Space Complexity | O(n × W) |

---

## Memoization vs Tabulation

| Feature | Memoization | Tabulation |
|---------|-------------|------------|
| Approach | Top-down | Bottom-up |
| Recursion | Yes | No |
| Stack Usage | High | None |
| Speed | Slightly slower | Faster |

---

## Real-world Applications

- Cargo loading
- Budget optimization
- Resource allocation

---

# 3.2 Longest Common Subsequence (LCS)

## Problem Description

Find the longest subsequence common to two strings.

---

## Why DP Works

### Overlapping Subproblems

Repeated substring comparisons occur frequently.

### Optimal Substructure

Solution depends on:
- matching current characters
- or choosing best previous result

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O(m × n) |
| Space Complexity | O(m × n) |

Where:
- m = length of first string
- n = length of second string

---

## Advantages

- Guarantees optimal solution
- Efficient compared to brute force

---

## Real-world Applications

- DNA sequence alignment
- File comparison systems
- Plagiarism detection

---

# 3.3 Matrix Chain Multiplication (MCM)

## Problem Description

Determine the optimal order of multiplying matrices to minimize scalar multiplication cost.

---

## Why DP Works

### Overlapping Subproblems

Subchains of matrices are repeatedly evaluated.

### Optimal Substructure

Optimal solution depends on the best split position.

---

## Complexity Analysis

| Metric | Value |
|--------|------|
| Time Complexity | O(n³) |
| Space Complexity | O(n²) |

Where:
- n = number of matrices

---

## Advantages

- Significant reduction in computation cost
- Finds globally optimal multiplication order

---

## Real-world Applications

- Scientific computing
- Machine learning
- Compiler optimization

---

# 4. Comparative Analysis

| Algorithm | Paradigm | Time Complexity | Space Complexity |
|-----------|-----------|----------------|-----------------|
| Activity Selection | Greedy | O(n log n) | O(1) |
| Dijkstra | Greedy | O((V+E) log V) | O(V+E) |
| Knapsack Memoization | DP | O(n×W) | O(n×W) |
| Knapsack Tabulation | DP | O(n×W) | O(n×W) |
| LCS | DP | O(m×n) | O(m×n) |
| MCM | DP | O(n³) | O(n²) |

---

# 5. Greedy vs Dynamic Programming

| Feature | Greedy | Dynamic Programming |
|---------|---------|---------------------|
| Decision Style | Local optimum | Global optimization |
| Memory Usage | Low | Higher |
| Complexity | Usually lower | Usually higher |
| Optimality Guarantee | Not always | Usually guaranteed |
| Subproblem Reuse | No | Yes |

---

# 6. Benchmark Observations

From empirical testing:

- Greedy algorithms execute faster due to fewer computations.
- DP algorithms consume more memory because of DP tables.
- Tabulation generally performs better than memoization due to iterative computation.
- Dijkstra performs efficiently on sparse graphs with priority queues.

---

# 7. Conclusion

The AOAS project successfully demonstrates the practical implementation
and analysis of Greedy Algorithms and Dynamic Programming techniques.

The study highlights:

- the importance of optimal substructure,
- the role of overlapping subproblems,
- trade-offs between memory and execution speed,
- and the applicability of optimization algorithms in real-world systems.

Greedy algorithms provide efficient solutions for problems with greedy choice properties,
while Dynamic Programming provides globally optimal solutions for complex recursive optimization problems.

The project forms a strong foundation for:
- algorithm design,
- optimization research,
- competitive programming,
- and real-world computational systems.
