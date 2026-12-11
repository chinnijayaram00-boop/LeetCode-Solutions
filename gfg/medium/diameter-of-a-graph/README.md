# Graph Diameter

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected connected graph with V vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly connected to vertex u.

Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.

 **Note:**  The graph does not contain any cycles.

 **Examples:** 

```
Input: adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 4 to vertices 5 (4 -> 0 -> 1 -> 2 -> 5).

```

```
Input: adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 2 to vertices 6 (2 -> 0 -> 3 -> 1 -> 6).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T00:47:21.434Z  

```java

class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        // First BFS: find farthest node from node 0
        int[] first = bfs(0, adj);

        int farthest = first[0];

        // Second BFS: find diameter from farthest node
        int[] second = bfs(farthest, adj);

        return second[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] dist = new int[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthest = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    dist[neighbor] = dist[node] + 1;

                    queue.offer(neighbor);

                    if (dist[neighbor] > maxDist) {
                        maxDist = dist[neighbor];
                        farthest = neighbor;
                    }
                }
            }
        }

        return new int[]{farthest, maxDist};
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-a-graph/1)