# Longest Mirror Subsequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an integer array `nums`.

A  **non-empty**   **subsequence** is called a  **mirror subsequence**  if the sum of its  **first half**  is equal to the sum of its  **second half**.

For subsequences of  **odd**  length, the  **middle**  element is ignored when comparing the two halves. In particular, a subsequence of length 1 is always a mirror subsequence.

Return an integer denoting the  **length**  of the  **longest mirror subsequence**  in `nums`.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [4,-5,9,2,3,-4]

 **Output:**  5

 **Explanation:** 

- One longest mirror subsequence is [4, -5, 9, 3, -4].
- Its first half is [4, -5], with sum 4 + (-5) = -1.
- The middle element 9 is ignored.
- Its second half is [3, -4], with sum 3 + (-4) = -1.
- Thus, this subsequence is a mirror subsequence of length 5.

 **Example 2:** 

 **Input:**  nums = [1,2,1,2]

 **Output:**  4

 **Explanation:** 

- The entire array is a mirror subsequence.
- Its first half is [1, 2], with sum 1 + 2 = 3.
- Its second half is [1, 2], with sum 1 + 2 = 3.
- Since both sums are equal, the answer is 4.

 **Example 3:** 

 **Input:**  nums = [1,2,3]

 **Output:**  1

 **Explanation:** 

There is no mirror subsequence of length 2 or 3, so the answer is 1.

 

 **Constraints:** 

- 1 <= nums.length <= 50
- -20 <= nums[i] <= 20

## Solution

**Language:** Java  
**Runtime:** 487 ms (beats 39.26%)  
**Memory:** 260 MB (beats 32.71%)  
**Submitted:** 2026-12-10T14:41:14.747Z  

```java
class Solution {
    private int[] nums;
    private int n;
    private byte[] memo;
    private final int OFFSET = 2000;
    public int longestMirrorSubsequence(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        this.memo = new byte[n * n * 4001];
        java.util.Arrays.fill(memo, (byte) -1);
        return solve(0, n - 1, 0);
    }
    private int solve(int i, int j, int diff) {
        if (i > j) {
            return diff == 0 ? 0 : -2;
        }
        int idx = (i * n + j) * 4001 + diff + OFFSET;
        if (memo[idx] != -1) {
            return memo[idx];
        }
        int ans = -2;
        if (diff == 0) {
            ans = 1;
        }
        ans = Math.max(ans, solve(i + 1, j, diff));
        ans = Math.max(ans, solve(i, j - 1, diff));
        if (i < j) {
            int newDiff = diff + nums[i] - nums[j];
            if (newDiff >= -2000 && newDiff <= 2000) {
                int res = solve(i + 1, j - 1, newDiff);
                if (res != -2) {
                    ans = Math.max(ans, 2 + res);
                }
            }
        }
        memo[idx] = (byte) ans;
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-mirror-subsequence/)