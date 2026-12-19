
import java.util.Arrays;

class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;

        if (n == 1) {
            return 0;
        }

        Arrays.sort(arr);

        // Initial difference
        int ans = arr[n - 1] - arr[0];

        // Minimum and maximum possible heights after modifications
        int small = arr[0] + k;
        int big = arr[n - 1] - k;

        for (int i = 1; i < n; i++) {

            // Skip if decreasing this tower makes it negative
            if (arr[i] - k < 0) {
                continue;
            }

            int minHeight = Math.min(small, arr[i] - k);

            int maxHeight = Math.max(big, arr[i - 1] + k);

            ans = Math.min(ans, maxHeight - minHeight);
        }

        return ans;
    }
}
