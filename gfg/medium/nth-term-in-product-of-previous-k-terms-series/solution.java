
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
