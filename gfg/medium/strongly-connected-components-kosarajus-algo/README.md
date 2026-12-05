# Count Strongly Connected Components

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a directed graph with  **V**  vertices labeled from  **0**  to  **V - 1**, represented by an adjacency list  **adj[][]**, find the number of strongly connected components (SCCs) in the graph.

A strongly connected component is a maximal set of vertices in which every vertex is reachable from every other vertex in the same set.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], [4], [3, 5], []]
Output: 3
Explanation: The strongly connected components are: {0, 1, 2}, {3, 4} and {5}. Therefore, the total number of SCCs is 3.
 
```

```
Input: adj[][] = [[1], [2], [0]]
Output: 1
Explanation: All of the nodes are connected to each other. So, there's only one SCC.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T01:15:15.930Z  

```java
class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) dfs(i, adj, vis, st);
        }

        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < V; i++)
            rev.add(new ArrayList<>());

        for (int i = 0; i < V; i++) {
            for (int j : adj.get(i)) {
                rev.get(j).add(i);
            }
        }

        Arrays.fill(vis, false);
        int count = 0;

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                dfs2(node, rev, vis);
                count++;
            }
        }

        return count;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] vis, Stack<Integer> st) {
        vis[node] = true;

        for (int x : adj.get(node)) {
            if (!vis[x]) dfs(x, adj, vis, st);
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> rev,
              boolean[] vis) {
        vis[node] = true;

        for (int x : rev.get(node)) {
            if (!vis[x]) dfs2(x, rev, vis);
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1)