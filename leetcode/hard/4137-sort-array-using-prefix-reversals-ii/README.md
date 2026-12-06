# Sort Array Using Prefix Reversals II

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an integer array `nums` of length `n`, where `nums` is a  **permutation**  of the integers in the range `[0, n - 1]`.

You are also given two integer arrays `pre` and `cost` of the same length.

In one operation, choose an index `i`, reverse the prefix of `nums` of length `pre[i]`, and pay `cost[i]`. You may perform any number of operations.

For example, reversing the first 3 elements of `[3, 0, 2, 1]` results in `[2, 0, 3, 1]`.

Return the  **minimum total cost**  required to sort the array in  **ascending**  order. If it is  **impossible**  to sort the array, return -1.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [3,2,0,1], pre = [2,3,4], cost = [2,3,7]

 **Output:**  9

 **Explanation:** 

- Reverse pre[2] = 4 elements with cost[2] = 7 to get nums = [1, 0, 2, 3].
- Reverse pre[0] = 2 elements with cost[0] = 2 to get nums = [0, 1, 2, 3].
- The total cost is 7 + 2 = 9.

 **Example 2:** 

 **Input:**  nums = [2,1,0], pre = [2,1], cost = [5,8]

 **Output:**  -1

 **Explanation:** 

It is impossible to sort the array using the given prefix lengths, so the answer is -1.

 **Example 3:** 

 **Input:**  nums = [0,1,3,2], pre = [2,3,4], cost = [1,1,9]

 **Output:**  12

 **Explanation:** 

- Reverse pre[1] = 3 elements with cost[1] = 1 to get nums = [3, 1, 0, 2].
- Reverse pre[2] = 4 elements with cost[2] = 9 to get nums = [2, 0, 1, 3].
- Reverse pre[1] = 3 elements with cost[1] = 1 to get nums = [1, 0, 2, 3].
- Reverse pre[0] = 2 elements with cost[0] = 1 to get nums = [0, 1, 2, 3].
- The total cost is 1 + 9 + 1 + 1 = 12.

 

 **Constraints:** 

- 1 <= n == nums.length <= 8
- 0 <= nums[i] <= n - 1
- 1 <= pre.length == cost.length <= n
- 1 <= pre[i] <= n
- 1 <= cost[i] <= 105
- nums is a permutation of integers from 0 to n - 1.
- pre consists of unique integers.

## Solution

**Language:** Java  
**Runtime:** 181 ms (beats 40.98%)  
**Memory:** 48.3 MB (beats 97.39%)  
**Submitted:** 2026-12-06T19:52:15.104Z  

```java
import java.util.*;

class Solution {
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;

        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++)
            fact[i] = fact[i - 1] * i;

        int[] davernolix = nums.clone();

        int total = fact[n];
        long[] dist = new long[total];
        Arrays.fill(dist, Long.MAX_VALUE);

        int start = rank(davernolix, fact);
        int[] target = new int[n];

        for (int i = 0; i < n; i++)
            target[i] = i;

        int end = rank(target, fact);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        dist[start] = 0;
        pq.offer(new long[]{0, start});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int state = (int) cur[1];

            if (d != dist[state]) continue;
            if (state == end) return (int) d;

            int[] arr = unrank(state, n, fact);

            for (int j = 0; j < pre.length; j++) {
                int[] next = arr.clone();

                int l = 0, r = pre[j] - 1;
                while (l < r) {
                    int t = next[l];
                    next[l++] = next[r];
                    next[r--] = t;
                }

                int nr = rank(next, fact);
                long nd = d + cost[j];

                if (nd < dist[nr]) {
                    dist[nr] = nd;
                    pq.offer(new long[]{nd, nr});
                }
            }
        }

        return -1;
    }

    private int rank(int[] a, int[] fact) {
        int res = 0;
        int n = a.length;

        for (int i = 0; i < n; i++) {
            int smaller = 0;
            for (int j = i + 1; j < n; j++)
                if (a[j] < a[i]) smaller++;

            res += smaller * fact[n - 1 - i];
        }
        return res;
    }

    private int[] unrank(int x, int n, int[] fact) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(i);

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            int f = fact[n - 1 - i];
            int idx = x / f;
            x %= f;
            a[i] = list.remove(idx);
        }

        return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-array-using-prefix-reversals-ii/)