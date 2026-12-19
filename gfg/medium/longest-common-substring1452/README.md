# Longest Common Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings **s1** and **s2**, find the length of the longest substring that appears in both strings.

 **Note:** The comparison is case-sensitive, meaning uppercase and lowercase characters are considered different (e.g., 'A' ≠ 'a').

 **Examples:** 

```
Input: s1 = "acbc", s2 = "abc"
Output: 2
Explanation: The longest common substring is "bc", which has a length of 2.
``` ```
Input: s1 = "YZ", s2 = "yz"
Output: 0
Explanation: Comparison is case-sensitive, so 'Y' ≠ 'y' and 'Z' ≠ 'z'. Hence, no common substring exists.

``` ```
Input: s1 = "abc", s2 = ""
Output: 0
Explanation: Since the second string is empty, no common substring exists.
```

## Solution

**Language:** Java  
**Runtime:** 0.45 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T19:20:39.388Z  

```java

class Solution {
    public int longCommSubstr(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        int[] dp = new int[m + 1];
        int maxLen = 0;

        for (int i = 1; i <= n; i++) {

            int[] curr = new int[m + 1];

            for (int j = 1; j <= m; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = dp[j - 1] + 1;

                    maxLen = Math.max(maxLen, curr[j]);
                } else {
                    curr[j] = 0;
                }
            }

            dp = curr;
        }

        return maxLen;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-common-substring1452/1)