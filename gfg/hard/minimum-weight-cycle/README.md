# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T12:42:10.665Z  

```java

class Solution {

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                int[] dist = new int[n];
                Arrays.fill(dist, Integer.MAX_VALUE);

                PriorityQueue<int[]> pq =
                    new PriorityQueue<>((a, b) -> a[1] - b[1]);

                dist[u] = 0;
                pq.offer(new int[]{u, 0});

                while (!pq.isEmpty()) {
                    int[] curr = pq.poll();

                    int node = curr[0];
                    int d = curr[1];

                    if (d != dist[node]) continue;

                    if (node == v) break;

                    for (ArrayList<Integer> e : adj.get(node)) {
                        int next = e.get(0);
                        int wt = e.get(1);

                        // Skip the selected undirected edge
                        if ((node == u && next == v && wt == w) ||
                            (node == v && next == u && wt == w)) {
                            continue;
                        }

                        if (dist[next] > d + wt) {
                            dist[next] = d + wt;
                            pq.offer(new int[]{next, dist[next]});
                        }
                    }
                }

                if (dist[v] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dist[v] + w);
                }
            }
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)