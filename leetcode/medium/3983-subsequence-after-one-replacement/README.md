# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 41.18%)  
**Memory:** 47.5 MB (beats 57.35%)  
**Submitted:** 2026-12-11T00:44:49.502Z  

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        int[] pre = new int[n];
        int[] suf = new int[n];
        //prefix matches
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                pre[i] = m;
            } else {
                pre[i] = j;
                j++;
            }
        }
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 &&t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                suf[i] = -1;
            } else {
                suf[i] = j;
                j--;
            }
        }
        // already in a subsequence
        if (pre[n - 1] != m) return true;
        //try replacement character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pre[i - 1];
            if (i > 0 && left == m) continue;
            int right = (i == n - 1) ? m : suf[i + 1];
            if (i < n - 1 && right == -1) continue;
            if (left + 1 < right) {
                return true;
            }
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)