# Subarrays with Max in Range

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]** and two integers **l** and **r**, find the number of subarrays whose maximum element lies in the range [l, r] (inclusive).

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5], l = 2, r = 5
Output: 14
Explanation: Valid subarrays are: [2], [3], [4], [5], [1, 2], [2, 3], [3, 4], [4, 5], [1, 2, 3], [2, 3, 4], [3, 4, 5], [1, 2, 3, 4], [2, 3, 4, 5], [1, 2, 3, 4, 5].
``` ```
Input: arr[] = [3, 1, 6, 4], l = 3, r = 6
Output: 9
Explanation: Valid subarrays are: [3], [6], [4], [3, 1], [1, 6], [6, 4], [3, 1, 6], [1, 6, 4], [3, 1, 6, 4].
``` ```
Input: arr[] = [1, 2, 3, 4], l = 5, r = 7
Output: 0
Explanation: There is no subarray where the maximum is at least 5 and at most 7.
```

## Solution

**Language:** Java  
**Runtime:** 0.35 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T03:55:02.567Z  

```java
class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return atMost(arr, r) - atMost(arr, l - 1);
    }

    private int atMost(int[] arr, int limit) {
        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] > limit) {
                left = right + 1;
            }

            count += right - left + 1;
        }

        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1)