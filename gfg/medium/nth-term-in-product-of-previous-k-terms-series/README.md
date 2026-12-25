# Nth Term of Product Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n** and an array **arr[]** of size **k,** representing the first k terms of a sequence, find the term **F(n)**. Each subsequent term is defined as the product of the previous k terms.

The sequence is defined as follows:

- F(i) = arr[i], for 0 ≤ i < k.
- F(i) = F(i - 1) × F(i - 2) ×... × F(i - k), for i ≥ k.

Here, F(i) represents the term at index i. Since the answer can be very large, return it modulo 109 + 7.

 **Note:** The sequence follows zero-based indexing.

### Examples:
```
Input: n = 5, arr[] = [1, 2]
Output: 32
Explanation: Each term is the product of the previous two terms. The sequence is [1, 2, 2, 4, 8, 32]. Therefore, F5 = 32.
``` ```
Input: n = 5, arr[] = [1, 2, 3]
Output: 648
Explanation: Each term is the product of the previous three terms. The sequence is [1, 2, 3, 6, 36, 648]. Therefore, F5 = 648.
``` ```
Input: n = 7, arr[] = [2, 3]
Output: 408146688
Explanation: The sequence is [2, 3, 6, 18, 108, 1944, 209952, 408146688]. Therefore, F7 = 408146688.
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T02:51:53.303Z  

```java

class Solution {
    static final long MOD = 1000000007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];

        long product = 1;
        int zeroCount = 0;

        // Initialize first k terms
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;

            if (dp[i] == 0) {
                zeroCount++;
            } else {
                product = (product * dp[i]) % MOD;
            }
        }

        // Sliding window
        for (int i = k; i <= n; i++) {

            dp[i] = (zeroCount > 0) ? 0 : product;

            if (i == n) {
                break;
            }

            // Remove the oldest term
            long oldValue = dp[i - k];

            if (oldValue == 0) {
                zeroCount--;
            } else {
                product = (product * modPow(oldValue, MOD - 2)) % MOD;
            }

            // Add the newly calculated term
            if (dp[i] == 0) {
                zeroCount++;
            } else {
                product = (product * dp[i]) % MOD;
            }
        }

        return (int) dp[n];
    }

    private long modPow(long base, long exp) {
        long result = 1;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1)