
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return count(grid, m, n, true)
             + count(grid, m, n, false);
    }

    private int count(int[][] grid, int m, int n,
                      boolean upward) {

        int[][] dp = new int[m][n];
        int count = 0;

        // Normal pyramid: bottom to top.
        // Inverse pyramid: top to bottom.
        int start = upward ? m - 1 : 0;
        int end = upward ? -1 : m;
        int step = upward ? -1 : 1;

        for (int i = start; i != end; i += step) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                    continue;
                }

                // Boundary cells can only form height 1.
                if (j == 0 || j == n - 1 ||
                    i - step < 0 || i - step >= m) {
                    dp[i][j] = 1;
                    continue;
                }

                dp[i][j] = 1 + Math.min(
                    dp[i - step][j - 1],
                    Math.min(
                        dp[i - step][j],
                        dp[i - step][j + 1]
                    )
                );

                // Exclude height 1 (single cell).
                count += dp[i][j] - 1;
            }
        }

        return count;
    }
}
