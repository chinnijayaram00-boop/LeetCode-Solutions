# Count Paths Between Two Vertices

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V** vertices numbered from  **0**  to **V - 1**, represented by an adjacency list  **adj[][]**, where adj[i] contains all vertices reachable from vertex i through a directed edge.

You are also given two vertices  **u**  and  **v**, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.

 **Note:**  Since the number of distinct paths can be very large, return modulo 109 + 7.

 **Examples:** 

```
Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
Output: 4
Explanation: 

There are 4 paths from 0 to 4.
0 -> 4
0 -> 1 -> 4
0 -> 2 -> 4
0 -> 1 -> 3 -> 2 -> 4.

```

```
Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
Output: 3
Explanation:

There are 3 paths from 0 to 3.
0 -> 3
0 -> 1 -> 3
0 -> 1 -> 2 -> 3.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T18:54:50.419Z  

```java
class Solution {
    static final int MOD = 1000000007;
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] indegree = new int[n];
        long[] dp = new long[n];
        for (int i = 0; i < n; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        dp[u] = 1;
        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int node : adj.get(curr)) {
                dp[node] = (dp[node] + dp[curr]) % MOD;
                indegree[node]--;
                if (indegree[node] == 0) {
                    q.add(node);
                }
            }
        }
        return (int) dp[v]; 
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)