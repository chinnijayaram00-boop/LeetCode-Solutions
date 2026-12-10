# Shortest Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected graph with  **V**  vertices numbered from 0 to V-1, represented by a 2D adjacency list  **adj[][]**, where adj[i] contains all vertices adjacent to vertex i.

Find the length of the shortest cycle in the graph. If the graph does not contain any cycle, return -1.

 **Note:** A cycle is a path that starts and ends at the same vertex without repeating any edge or vertex (except the start/end vertex). The shortest cycle is the one with the minimum number of edges.

 **Examples:** 

```
Input: adj[][] = [[5, 6], [5, 6, 4], [6, 3], [2, 4], [3, 1], [0, 1], [0, 1, 2]]

Output: 4
Explanation: Possible cycles are: 
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
1 -> 4 -> 3 -> 2 -> 6 -> 1 (length = 5)
The smallest one is 0 -> 5 -> 1 -> 6 -> 0, with length 4. 
```

```
Input: adj[][] = [[5, 6], [2, 4, 5, 6], [1, 6, 3], [2, 4], [1, 3], [0, 1], [0, 1, 2]]

Output: 3
Explanation: Possible cycles include:
1 -> 2 -> 6 -> 1 (length = 3)
1 -> 2 -> 3 -> 4 -> 1 (length = 4)
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
The smallest one is 1 -> 2 -> 6 -> 1, with length 3.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T01:09:04.719Z  

```java

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size(), ans = Integer.MAX_VALUE;

        for (int s = 0; s < n; s++) {
            int[] d = new int[n], p = new int[n];
            Arrays.fill(d, -1);
            Arrays.fill(p, -1);

            Queue<Integer> q = new LinkedList<>();
            q.add(s);
            d[s] = 0;

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    if (d[v] == -1) {
                        d[v] = d[u] + 1;
                        p[v] = u;
                        q.add(v);
                    } 
                    else if (p[u] != v) {
                        ans = Math.min(ans, d[u] + d[v] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-cycle/1)