# Minimum Subsets with Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array **arr[]**, divide its elements into minimum number of subsets such that no subset contains duplicate elements.

### Examples:
```
Input: arr[] = [1, 2, 3, 4]
Output: 1
Explanation: All elements are distinct, so the entire array can be placed in a single subset: [1, 2, 3, 4].
``` ```
Input: arr[] = [1, 2, 3, 3]
Output: 2
Explanation: Since the element 3 appears twice, at least two subsets are required. We can partition the array into two subsets [1, 2, 3] and [3] or [1, 3] and [2, 3] such that both subsets have distinct elements.
```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T07:28:03.598Z  

```java

import java.util.*;

class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int maxFreq = 0;

        for (int num : arr) {
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);

            maxFreq = Math.max(maxFreq, freq);
        }

        return maxFreq;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1)