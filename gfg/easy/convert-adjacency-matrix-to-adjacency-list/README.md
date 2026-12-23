# Adjacency Matrix to List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an undirected graph represented by its adjacency matrix **mat[][]** where,

- mat[i][j] = 1 indicates that there is an edge between vertex i and vertex j
- And mat[i][j] = 0 indicates no edge.

Your task is to convert the given adjacency matrix into its corresponding adjacency list representation. In the resulting adjacency list, each element adj[i] should contain all vertices that are directly connected to vertex i.

 **Examples :** 

```
Input: mat[][] = [[0, 1, 0, 1], [1, 0, 1, 0], [0, 1, 0, 1], [1, 0, 1, 0]]
Output: [[1, 3], [0, 2], [1, 3], [0, 2]]
Explanation: 
    
The adjacency matrix represents the graph above and hence the adjacency list is [[1, 3], [0, 2], [1, 3], [0, 2]].
``` ```
Input: mat[][] = [[0, 1, 1, 0, 0], [1, 0, 1, 0, 0], [1, 1, 0, 1, 1], [0, 0, 1, 0, 0], [0, 0, 1, 0, 0]]
Output: [[1, 2], [0, 2], [0, 1, 3, 4], [2], [2]]
Explanation: 

The adjacency matrix represents the graph above and hence the adjacency list is [[1, 2], [0, 2], [0, 1, 3, 4], [2], [2]].

```

## Solution

**Language:** Java  
**Runtime:** 0.29 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:26:12.043Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> matToAdj(int[][] mat) {
        int n = mat.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    adj.get(i).add(j);
                }
            }
        }
       return adj; 
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-adjacency-matrix-to-adjacency-list/1)