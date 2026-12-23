# Sum of Dependencies in Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a directed graph with  **V** nodes, and the graph's edges are represented as a 2D array, **edges[][]**. Each row in the array represents a directed edge (**u**, **v**), meaning there is a directed edge from node u to node v. If there is a directed edge from u to v, it means that u depends on v. The Number of Dependencies (NoD) for a node x is the total count of nodes that x depends upon.

Your task is to calculate the sum of the Number of Dependencies (NoD) for all nodes in the graph.

 **Examples:** 

```
Input: V = 4, E = 4, edges[][] = [[0,2],[0,3],[1,3],[2,3]]

Output: 4
Explanation: A depends on C and D, so its NoD is 2. B depends on D, so its NoD is 1. C also depends on D, so its NoD is 1. D has no dependencies, so its NoD is 0. Hence, the sum is 2 + 1 + 1 + 0 = 4.
``` ```
Input: V = 4, E = 3, edges[][] = [[0,3],[0,2],[0,1]]
Output: 3
Explanation: The sum of dependencies: 3 + 0 + 0 + 0 = 3.
```

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:16:31.319Z  

```java
class Solution {
    int sumOfDependencies(int V, int[][] edges) {
        // code here
        return edges.length;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-dependencies-in-a-graph5311/1)