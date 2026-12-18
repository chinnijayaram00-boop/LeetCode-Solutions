
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        // Store input midway as required
        int[][] cavolinexy = {nums, cost};

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;

        // DP
        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {

                long sumNums = prefixNums[i];

                long sumCost = prefixCost[i] - prefixCost[j];

                long extraCost = (long) k *
                                 (prefixCost[n] - prefixCost[j]);

                long total = dp[j]
                           + sumNums * sumCost
                           + extraCost;

                dp[i] = Math.min(dp[i], total);
            }
        }

        return dp[n];
    }
}
