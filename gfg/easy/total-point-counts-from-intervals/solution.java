
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            diff[r + 1] -= count;
        }

        int[] ans = new int[n];
        ans[0] = diff[0];

        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] + diff[i];
        }

        return ans;
    }
}
