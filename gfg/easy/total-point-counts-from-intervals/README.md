# Total Point Counts from Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n** representing the number of points numbered from **0** to **n - 1** and a 2D array **intervals[][]**, where each intervals[i] = [l, r, count] represents an operation that adds count to every point in the range [l, r] (inclusive).

Initially, the count at each point is 0. Return an array of size n containing the total count at each point after applying all the given operations.

 **Examples:** 

```
Input: n = 5, intervals[][] = [[0, 1, 9], [1, 3, 5], [2, 4, 7]]
Output: [9, 14, 12, 12, 7]
Explanation: Initially, all points have a count of 0.
Interval [0, 1, 9] updates the counts to [9, 9, 0, 0, 0].
Interval [1, 3, 5] updates the counts to [9, 14, 5, 5, 0].
Interval [2, 4, 7] updates the counts to [9, 14, 12, 12, 7].
``` ```
Input: n = 4, intervals[][] = [[0, 2, 2], [1, 3, 3]]
Output: [2, 5, 5, 3]
Explanation: Initially, all points have a count of 0. 
Interval [0, 2, 2] updates the counts to [2, 2, 2, 0]. 
Interval [1, 3, 3] updates the counts to [2, 5, 5, 3].
```

## Solution

**Language:** Java  
**Runtime:** 0.53 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T18:46:38.975Z  

```java

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            diff[r + 1] -= count;
        }

        int[] ans = new int[n];
        ans[0] = diff[0];

        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] + diff[i];
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/total-point-counts-from-intervals/1)