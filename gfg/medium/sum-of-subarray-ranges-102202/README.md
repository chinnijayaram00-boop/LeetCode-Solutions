# Sum of Subarray Ranges

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]**, find the sum of the ranges of all possible non-empty subarrays.

The range of a subarray is defined as the difference between its maximum and minimum elements (i.e., maximum - minimum).

 **Note:** The sum of all subarray ranges is guaranteed to fit in a 32-bit signed integer.

 **Examples:** 

```
Input: arr[] = [1, 2, 3]
Output: 4
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[1] -> 1 - 1 = 0
[2] -> 2 - 2 = 0
[3] -> 3 - 3 = 0
[1, 2] -> 2 - 1 = 1
[2, 3] -> 3 - 2 = 1
[1, 2, 3] -> 3 - 1 = 2 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
``` ```
Input: arr[] = [-32, 0, -2, 72]
Output: 318
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[-32] -> -32 - (-32) = 0
[0] -> 0 - 0 = 0 [-2] -> -2 - (-2) = 0 [72] -> 72 - 72 = 0 [-32, 0] -> 0 - (-32) = 32 [0, -2] -> 0 - (-2) = 2 [-2, 72] -> 72 - (-2) = 74 [-32, 0, -2] -> 0 - (-32) = 32 [0, -2, 72] -> 72 - (-2) = 74 [-32, 0, -2, 72] -> 72 - (-32) = 104 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 0 + 32 + 2 + 74 + 32 + 74 + 104 = 318.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-28T03:50:47.747Z  

```java

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;

        int[] left = new int[n];
        int[] right = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        // Contribution as minimum
        // Previous Smaller Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next Smaller Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            sumMin += (long) arr[i] * (i - left[i]) * (right[i] - i);
        }

        st.clear();

        // Contribution as maximum
        // Previous Greater Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next Greater Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            sumMax += (long) arr[i] * (i - left[i]) * (right[i] - i);
        }

        return (int) (sumMax - sumMin);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1)