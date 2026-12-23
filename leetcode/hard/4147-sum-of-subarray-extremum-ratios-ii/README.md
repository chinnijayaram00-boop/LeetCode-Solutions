# Sum of Subarray Extremum Ratios II

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an integer array `nums`.

For a **subarray**, let:

- `mx` be the **maximum** value of the subarray.
- `mn` be the **minimum** value of the subarray.

The **extremum ratio** of a subarray is defined as `mx / mn`, where the division is performed **exactly** without rounding. For example, `3 / 2 = 1.5` and `7 / 4 = 1.75`.

Return the sum of the **extremum ratios** of all subarrays of `nums`.

Answers with a **relative error** of at most `10-5` will be accepted. Standard 64-bit floating-point types, such as `double` in C++ and Java, `Number` in JavaScript, and `float` in Python, provide sufficient precision to meet this tolerance.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,3,2]

 **Output:** 10.50000

 **Explanation:** 

Subarray	Values	Maximum Value	Minimum Value	Extremum Ratio
nums[0..0]	[1]	1	1	1 / 1 = 1
nums[0..1]	[1, 3]	3	1	3 / 1 = 3
nums[0..2]	[1, 3, 2]	3	1	3 / 1 = 3
nums[1..1]	[3]	3	3	3 / 3 = 1
nums[1..2]	[3, 2]	3	2	3 / 2 = 1.5
nums[2..2]	[2]	2	2	2 / 2 = 1

The sum of the extremum ratios of all 6 subarrays is `1 + 3 + 3 + 1 + 1.5 + 1 = 10.5`.

 **Example 2:** 

 **Input:** nums = [3,7]

 **Output:** 4.33333

 **Explanation:** 

Subarray	Values	Maximum Value	Minimum Value	Extremum Ratio
nums[0..0]	[3]	3	3	3 / 3 = 1
nums[0..1]	[3, 7]	7	3	7 / 3 ≈ 2.33333
nums[1..1]	[7]	7	7	7 / 7 = 1

The sum of the extremum ratios of all 3 subarrays is `1 + 7 / 3 + 1 ≈ 4.33333`.

 **Example 3:** 

 **Input:** nums = [6,6,6,6,6]

 **Output:** 15.00000

 **Explanation:** 

-

All 15 subarrays have a maximum value of 6 and a minimum value of 6. Thus, each subarray has an extremum ratio of `6 / 6 = 1`.

-

Therefore, the sum of the extremum ratios of all subarrays is 15.

 

 **Constraints:** 

- `1 <= nums.length <= 5 * 104`
- `1 <= nums[i] <= 5 * 104`

## Solution

**Language:** Java  
**Runtime:** 159 ms (beats 52.35%)  
**Memory:** 80.9 MB (beats 62.74%)  
**Submitted:** 2026-12-23T08:05:33.481Z  

```java

class Solution {
    int[] nums;

    public double extremumRatioSum(int[] nums) {
        this.nums = nums;
        return dfs(0, nums.length - 1);
    }

    double dfs(int l, int r) {
        if (l == r) return 1.0;

        int mid = (l + r) / 2;
        int L = mid - l + 1;
        int R = r - mid;

        int[] lmx = new int[L];
        int[] lmn = new int[L];
        int[] rmx = new int[R];
        int[] rmn = new int[R];

        int mx = nums[mid], mn = nums[mid];

        for (int i = 0; i < L; i++) {
            int v = nums[mid - i];
            mx = Math.max(mx, v);
            mn = Math.min(mn, v);
            lmx[i] = mx;
            lmn[i] = mn;
        }

        mx = mn = nums[mid + 1];

        for (int j = 0; j < R; j++) {
            int v = nums[mid + 1 + j];
            mx = Math.max(mx, v);
            mn = Math.min(mn, v);
            rmx[j] = mx;
            rmn[j] = mn;
        }

        double[] inv = new double[R + 1];
        double[] psum = new double[R + 1];
        double[] pratio = new double[R + 1];

        for (int j = 0; j < R; j++) {
            inv[j + 1] = inv[j] + 1.0 / rmn[j];
            psum[j + 1] = psum[j] + rmx[j];
            pratio[j + 1] = pratio[j] + (double) rmx[j] / rmn[j];
        }

        double ans = 0.0;
        int p1 = -1, p2 = -1;

        for (int i = 0; i < L; i++) {
            while (p1 + 1 < R && lmx[i] >= rmx[p1 + 1])
                p1++;

            while (p2 + 1 < R && lmn[i] <= rmn[p2 + 1])
                p2++;

            int a = Math.min(p1, p2);
            int b = Math.max(p1, p2);

            ans += (a + 1) * (double) lmx[i] / lmn[i];
            ans += pratio[R] - pratio[b + 1];

            if (p2 < p1) {
                ans += lmx[i] * (inv[p1 + 1] - inv[p2 + 1]);
            } else if (p1 < p2) {
                ans += (psum[p2 + 1] - psum[p1 + 1]) / lmn[i];
            }
        }

        return ans + dfs(l, mid) + dfs(mid + 1, r);
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-ii/)