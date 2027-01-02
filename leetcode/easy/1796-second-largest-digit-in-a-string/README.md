# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 28.12%)  
**Memory:** 42.7 MB (beats 84.57%)  
**Submitted:** 2027-01-02T03:50:15.870Z  

```java

class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if (num > max) {
                    second = max;
                    max = num;
                } 
                else if (num < max && num > second) {
                    second = num;
                }
            }
        }

        return second;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)