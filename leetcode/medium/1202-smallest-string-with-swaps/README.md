# Smallest String With Swaps

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs`  **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

 

Original
Java
 **Example 1:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"

```

 **Example 2:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
```

 **Example 3:** 

```
Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"

```

 

 **Constraints:** 

- 1 <= s.length <= 10^5
- 0 <= pairs.length <= 10^5
- 0 <= pairs[i][0], pairs[i][1] < s.length
- s only contains lower case English letters.

## Solution

**Language:** Java  
**Runtime:** 61 ms (beats 23.32%)  
**Memory:** 85.4 MB (beats 75.30%)  
**Submitted:** 2026-12-02T02:19:37.093Z  

```java

class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 1: Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 2: Group characters by component
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 3: Build smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/smallest-string-with-swaps/)