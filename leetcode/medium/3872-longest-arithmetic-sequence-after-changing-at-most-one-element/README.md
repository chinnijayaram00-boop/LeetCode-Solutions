# Longest Arithmetic Sequence After Changing At Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

A subarray is **arithmetic** if the difference between consecutive elements in the subarray is constant.

You can replace **at most one** element in `nums` with any **integer**. Then, you select an arithmetic subarray from `nums`.

Return an integer denoting the **maximum** length of the arithmetic subarray you can select.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [9,7,5,10,1]

 **Output:** 5

 **Explanation:** 

- Replace `nums[3] = 10` with 3. The array becomes `[9, 7, 5, 3, 1]`.
- Select the subarray `[ **9, 7, 5, 3, 1** ]`, which is arithmetic because consecutive elements have a common difference of -2.

 **Example 2:** 

 **Input:** nums = [1,2,6,7]

 **Output:** 3

 **Explanation:** 

- Replace `nums[0] = 1` with -2. The array becomes `[-2, 2, 6, 7]`.
- Select the subarray `[ **-2, 2, 6**, 7]`, which is arithmetic because consecutive elements have a common difference of 4.

 

 **Constraints:** 

- `4 <= nums.length <= 105`
- `1 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 103 ms (beats 38.00%)  
**Memory:** 217.5 MB (beats 44.00%)  
**Submitted:** 2026-12-17T03:57:58.906Z  

```java

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[][] pre = new int[n][2];
        int[][] suf = new int[n][2];

        // pre[i][0] = length of arithmetic subarray ending at i
        // pre[i][1] = common difference

        pre[0][0] = 1;
        pre[0][1] = 0;

        int ans = 1;

        // Calculate prefix information
        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i][0] = pre[i - 1][0] + 1;
                pre[i][1] = d;
            } else {
                pre[i][0] = 2;
                pre[i][1] = d;
            }

            ans = Math.max(ans, pre[i][0]);
        }

        if (ans == n) {
            return n;
        }

        // We can always extend an existing arithmetic subarray by 1
        ans++;

        // Calculate suffix information
        suf[n - 1][0] = 1;
        suf[n - 1][1] = 0;

        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i][0] = suf[i + 1][0] + 1;
                suf[i][1] = d;
            } else {
                suf[i][0] = 2;
                suf[i][1] = d;
            }
        }

        // Try changing each middle element
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            // Replacement must be an integer
            if (diff % 2 != 0) {
                continue;
            }

            diff /= 2;

            // Extend left side
            if (pre[i - 1][1] == diff) {
                ans = Math.max(ans, pre[i - 1][0] + 2);
            }

            // Extend right side
            if (suf[i + 1][1] == diff) {
                ans = Math.max(ans, suf[i + 1][0] + 2);
            }

            // Join left and right sides
            if (pre[i - 1][1] == diff &&
                suf[i + 1][1] == diff) {

                ans = Math.max(
                    ans,
                    pre[i - 1][0] + suf[i + 1][0] + 1
                );
            }
        }

        return ans;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)