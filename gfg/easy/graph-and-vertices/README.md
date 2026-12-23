# Count Graphs with n Vertices

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n** representing number of vertices. Find out how many undirected graphs (not necessarily connected) can be constructed out of a given n number of vertices.

 **Examples:** 

```
Input: 2
Output: 2
Explanation: One graph would have both vertices connected and other not
``` ```
Input: 3
Output: 8
Explanation:
 
``` ```
Input: 5
Output: 1024
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:17:59.041Z  

```java
class Solution {
    static long count(int n) {
        long edges = (long) n * (n - 1) / 2;
        return 1L << edges;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/graph-and-vertices/1)