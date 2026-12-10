class Solution {
    private int[] nums;
    private int n;
    private byte[] memo;
    private final int OFFSET = 2000;
    public int longestMirrorSubsequence(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        this.memo = new byte[n * n * 4001];
        java.util.Arrays.fill(memo, (byte) -1);
        return solve(0, n - 1, 0);
    }
    private int solve(int i, int j, int diff) {
        if (i > j) {
            return diff == 0 ? 0 : -2;
        }
        int idx = (i * n + j) * 4001 + diff + OFFSET;
        if (memo[idx] != -1) {
            return memo[idx];
        }
        int ans = -2;
        if (diff == 0) {
            ans = 1;
        }
        ans = Math.max(ans, solve(i + 1, j, diff));
        ans = Math.max(ans, solve(i, j - 1, diff));
        if (i < j) {
            int newDiff = diff + nums[i] - nums[j];
            if (newDiff >= -2000 && newDiff <= 2000) {
                int res = solve(i + 1, j - 1, newDiff);
                if (res != -2) {
                    ans = Math.max(ans, 2 + res);
                }
            }
        }
        memo[idx] = (byte) ans;
        return ans;
    }
}