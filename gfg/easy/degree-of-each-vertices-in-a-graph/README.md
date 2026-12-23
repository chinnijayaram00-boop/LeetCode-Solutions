# Degree For Each Vertex

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a directed graph with **V** vertices numbered from **0**  to **V - 1**, represented by an edge list **edges[][]**, where edges[i] = [u, v] represents a directed edge from vertex u to vertex v, find the in-degree and out-degree of every vertex.

The in-degree of a vertex is the number of incoming edges, and its out-degree is the number of outgoing edges.

Return a 2D array in which each row contains the in-degree and out-degree of the corresponding vertex, in that order.

 **Examples :** 

```
Input: V = 4, edges[][] = [[0, 1], [0, 3], [1, 0], [2, 0], [3, 0], [3, 2]]
    
Output: [[3, 2], [1, 1], [1, 1], [1, 2]] 
Explanation: 
Vertex 0 has 3 incoming and 2 outgoing edges.
Vertex 1 has 1 incoming and 1 outgoing edges.
Vertex 2 has 1 incoming and 1 outgoing edges.
Vertex 3 has 1 incoming and 2 outgoing edges.

``` ```
Input: V = 5, edges[][] = [[0, 1], [0, 3], [1, 2], [2, 4], [3, 4], [4, 1]]
    
Output: [[0, 2], [2, 1], [1, 1], [1, 1], [2, 1]]
Explanation: 
Vertex 0 has 0 incoming and 2 outgoing edges.
Vertex 1 has 2 incoming and 1 outgoing edges.
Vertex 2 has 1 incoming and 1 outgoing edges.
Vertex 3 has 1 incoming and 1 outgoing edges.
Vertex 4 has 2 incoming and 1 outgoing edges.
```

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:34:13.244Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> findInOutDegree(int V, int[][] edges) {
        //   code here
        int[] in = new int[V];
        int[] out = new int[V];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            out[u]++;
            in[v]++;
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            ArrayList<Integer> list = new ArrayList<>();
            list.add(in[i]);
            list.add(out[i]);
            ans.add(list);
        }
        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/degree-of-each-vertices-in-a-graph/1)