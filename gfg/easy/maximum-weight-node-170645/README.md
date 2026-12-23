# Maximum Weight Node

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array exits[] of size n, where each index represents a node and exits[i] represents the node that node i points to. If exits[i] = -1, node i does not point to any node.

The weight of a node i is the sum of the indices of all nodes that point to node i.

Find the node with the maximum weight. If multiple nodes have the same maximum weight, return the node with the largest index.

 **Note:** Nodes are indexed from 0 to n - 1. A node has a weight of 0 if no other node points to it.

  Examples:  

```
Input: exits[] = [2, 0, -1, 2]
Output: 2
Explanation: Nodes 1 and 3 point as follows: 1 → 0 → 2 ← 3. 
The weights are weight[0] = 1, weight[1] = 0, weight[2] = 0 + 3 = 3, and weight[3] = 0. Thus, node 2 has the maximum weight.
``` ```
Input: exits[] = [-1]
Output: 0
Explanation: No node points to node 0, so its weight is 0. Since it is the only node, the answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:21:08.165Z  

```java
class Solution {
    public int maxWeightNode(int[] exits) {
        int n = exits.length;
        long[] weight = new long[n];
        for (int i = 0; i < n; i++) {
            if (exits[i] != -1) {
                weight[exits[i]] += i;
            }
        }
        int ans = 0; 
        long max = 0;
        for (int i = 0; i < n; i++) {
            if (weight[i] >= max) {
                max = weight[i];
                ans = i;
            }
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-weight-node--170645/1)