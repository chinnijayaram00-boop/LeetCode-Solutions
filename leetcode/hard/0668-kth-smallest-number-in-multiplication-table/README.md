# Kth Smallest Number in Multiplication Table

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Nearly everyone has used the Multiplication Table. The multiplication table of size `m x n` is an integer matrix `mat` where `mat[i][j] == i * j` (**1-indexed**).

Given three integers `m`, `n`, and `k`, return *the* `kth` *smallest element in the* `m x n` *multiplication table*.

 

Original
Java
 **Example 1:** 

```
Input: m = 3, n = 3, k = 5
Output: 3
Explanation: The 5th smallest number is 3.

```

 **Example 2:** 

```
Input: m = 2, n = 3, k = 6
Output: 6
Explanation: The 6th smallest number is 6.

```

 

 **Constraints:** 

- `1 <= m, n <= 3 * 104`
- `1 <= k <= m * n`

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 29.52%)  
**Memory:** 41.9 MB (beats 12.44%)  
**Submitted:** 2027-01-02T07:42:01.644Z  

```java
class Solution {
    public int findKthNumber(int m, int n, int k) {
        int low = 1;
        int high = m * n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = 0;
            for (int i = 1; i <= m; i++) {
                count += Math.min(n, mid / i);
            }
            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/)