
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
