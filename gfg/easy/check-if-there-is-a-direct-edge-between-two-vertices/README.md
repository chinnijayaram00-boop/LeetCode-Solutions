# Direct Edge Between Two Vertices

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an undirected graph containing **V** vertices numbered from 0 to V - 1, represented by a 2D adjacency list **adj[][]**, where each **adj[i]** represents the list of vertices connected to vertex **i**. You are also given two vertices **u** and **v**. Determine whether there is a direct edge between u and v in the graph.

 **Examples :** 

```
Input: adj[][] = [[1, 3, 4], [0, 2], [1, 4], [0], [0, 2]], u = 0, v = 3
   
Output: true 
Explanation: The graph contains edges (0-1), (0-4), (0-3) (1-2) and (2-4). Since there is a direct edge between vertices 0 and 3, the output is true.
``` ```
Input: adj[][] = [[2, 3, 4], [3], [0, 3], [0, 1, 2], [0]], u = 3, v = 4
   
Output: false
Explanation: The graph contains edges (0-2), (0-3), (0-4), (1-3) and (2-3). Since there is no direct edge between vertices 3 and 4, the output is false.
```

## Solution

**Language:** Java  
**Runtime:** 0.18 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:13:30.171Z  

```java
class Solution {
    public boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        for (int node : adj.get(u)) {
            if (node == v) {
                return true;
            }
        }
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-there-is-a-direct-edge-between-two-vertices/1)