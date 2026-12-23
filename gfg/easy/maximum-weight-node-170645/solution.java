class Solution {
    public int maxWeightNode(int[] exits) {
        int n = exits.length;
        long[] weight = new long[n];
        for (int i = 0; i < n; i++) {
            if (exits[i] != -1) {
                weight[exits[i]] += i;
            }
        }
        int ans = 0; 
        long max = 0;
        for (int i = 0; i < n; i++) {
            if (weight[i] >= max) {
                max = weight[i];
                ans = i;
            }
        }
        return ans;
    }
}