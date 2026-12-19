# Minimize the Heights

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** representing the heights of n towers and a positive integer **k**. For each tower, perform exactly one of the following operations exactly once:

- Increase its height by k, or
- Decrease its height by k.

After performing the operation on every tower, the height of any tower must not become negative.

Return the minimum possible difference between the heights of the tallest and the shortest towers after modifying all the towers.

 **Examples :** 

```
Input: k = 2, arr[] = [1, 5, 8, 10]
Output: 5
Explanation: The array can be modified as [1+k, 5-k, 8-k, 10-k] = [3, 3, 6, 8]. The difference between the largest and the smallest is 8-3 = 5.

``` ```
Input: k = 3, arr[] = [3, 9, 12, 16, 20]
Output: 11
Explanation: The array can be modified as [3+k, 9+k, 12-k, 16-k, 20-k] = [6, 12, 9, 13, 17]. The difference between the largest and the smallest is 17-6 = 11. 

```

## Solution

**Language:** Java  
**Runtime:** 0.24 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T04:50:59.620Z  

```java

import java.util.Arrays;

class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;

        if (n == 1) {
            return 0;
        }

        Arrays.sort(arr);

        // Initial difference
        int ans = arr[n - 1] - arr[0];

        // Minimum and maximum possible heights after modifications
        int small = arr[0] + k;
        int big = arr[n - 1] - k;

        for (int i = 1; i < n; i++) {

            // Skip if decreasing this tower makes it negative
            if (arr[i] - k < 0) {
                continue;
            }

            int minHeight = Math.min(small, arr[i] - k);

            int maxHeight = Math.max(big, arr[i - 1] + k);

            ans = Math.min(ans, maxHeight - minHeight);
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimize-the-heights3351/1)