# Reachable Rooms

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **n**  rooms and unidirectional gates represented by a 2D array  **gates[][]**, where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.

A room is considered  **reachable**  from another room if there exists a direct gate or a path consisting of one or more gates connecting them.

Return the total number of rooms that can be reached from every other room.

 **Examples:** 

```
Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output: 2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 
Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. 
```

```
Input: n = 2, gates[][] = [[1, 2]]
Output: 1
Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T19:09:06.161Z  

```java
class Solution {
    int reachableRooms(int n, int gates[][]) {
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] rev = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            rev[v].add(u);
        }
        boolean[] visited = new boolean[n + 1];
        int[] order = new int[n];
        int[] next = new int[n + 1];
        int[] stack = new int[n];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (visited[i]) continue;
            int top = 0;
            stack[top++] = i;
            visited[i] = true;
            while (top > 0) {
                int u = stack[top - 1];
                if (next[u] < adj[u].size()) {
                    int v = adj[u].get(next[u]++);
                    if (!visited[v]) {
                        visited[v] = true;
                        stack[top++] = v;
                    }
                }
                else {
                    order[idx++] = u;
                    top--;
                }
            }
        }
        int[] comp = new int[n + 1];
        Arrays.fill(comp, -1);
        int[] size = new int[n];
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            int start = order[i];
            if (comp[start] != -1) continue;
            int top = 0;
            stack[top++] = start;
            comp[start] = count;
            while (top > 0) {
                int u = stack[--top];
                size[count]++;
                for (int v : rev[u]) {
                    if (comp[v] == -1) {
                        comp[v] = count;
                        stack[top++] = v;
                    }
                }
            }
            count++;
        }
        boolean[] hasOutgoing = new boolean[count];
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];
            if (comp[u] != comp[v]) {
                hasOutgoing[comp[u]] = true;
            }
        }
        int sinkCount = 0;
        int answer = 0;
        for (int i = 0; i < count; i++) {
            if (!hasOutgoing[i]) {
                sinkCount++;
                answer = size[i];
            }
        }
        return sinkCount == 1 ? answer : 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kill-captain-america0228/1)