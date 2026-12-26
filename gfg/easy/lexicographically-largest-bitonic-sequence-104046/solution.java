class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        int maxLen = 2 * (r - l) + 1;

        if (n > maxLen) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        int peak = r;

        int inc = Math.max(2, n - (r - l));
        int dec = n - inc + 1;

        int start = peak - inc + 1;

        int idx = 0;

        // Increasing part
        for (int i = start; i <= peak; i++) {
            ans[idx++] = i;
        }

        // Decreasing part
        for (int i = peak - 1; i >= peak - dec + 1; i--) {
            ans[idx++] = i;
        }

        return ans;
    }
}
