# Euler Circuit and Path

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An Eulerian Path is a path in a graph that visits every edge exactly once. An Eulerian Circuit is an Eulerian Path that starts and ends at the same vertex.

Given an undirected graph represented by an adjacency list **adj[][]**, where adj[i] contains all vertices connected to vertex i by an edge, determine whether the graph contains an Eulerian Path or an Eulerian Circuit.

- Return 2 if the graph contains an Eulerian Circuit.
- Return 1 if the graph contains an Eulerian Path but not an Eulerian Circuit.
- Return 0 if the graph contains neither.

 **Examples** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1]]

Output: 2
Explanation: Following is an eulerian circuit in the mentioned graph: 1 -> 2 -> 0 -> 1
``` ```
Input: adj[][] = [[1, 2], [0], [0]]

Output: 1
Explanation: Following is an eulerian path in the mentioned graph: 1 -> 0 -> 2
```

## Solution

**Language:** Java  
**Runtime:** 0.61 s  
**Memory:** N/A  
**Submitted:** 2026-12-15T18:37:21.469Z  

```java

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int odd = 0;

        // Count vertices having odd degree
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        // Check connectivity using DFS
        boolean[] visited = new boolean[V];

        int start = -1;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
                break;
            }
        }

        // No edges
        if (start == -1) {
            return 2;
        }

        dfs(start, adj, visited);

        // Check disconnected components
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }

        // Determine Eulerian Path or Circuit
        if (odd == 0) {
            return 2;
        } 
        else if (odd == 2) {
            return 1;
        }

        return 0;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited) {

        visited[node] = true;

        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, adj, visited);
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/euler-circuit-and-path/1)