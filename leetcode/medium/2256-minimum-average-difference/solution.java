class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0, left = 0;

        for (int x : nums) {
            total += x;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];
            total -= nums[i];

            long a = left / (i + 1);
            long b = (i == n - 1) ? 0 : total / (n - i - 1);

            long diff = Math.abs(a - b);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}