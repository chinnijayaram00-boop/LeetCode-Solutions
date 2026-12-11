class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        int[] pre = new int[n];
        int[] suf = new int[n];
        //prefix matches
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                pre[i] = m;
            } else {
                pre[i] = j;
                j++;
            }
        }
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 &&t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                suf[i] = -1;
            } else {
                suf[i] = j;
                j--;
            }
        }
        // already in a subsequence
        if (pre[n - 1] != m) return true;
        //try replacement character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pre[i - 1];
            if (i > 0 && left == m) continue;
            int right = (i == n - 1) ? m : suf[i + 1];
            if (i < n - 1 && right == -1) continue;
            if (left + 1 < right) {
                return true;
            }
        }
        return false;
    }
}