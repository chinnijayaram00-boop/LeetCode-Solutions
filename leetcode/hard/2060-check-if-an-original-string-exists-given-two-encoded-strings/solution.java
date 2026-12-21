
class Solution {
    Boolean[][][] memo = new Boolean[41][41][2001];

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 1000);
    }

    private boolean dfs(String s1, String s2, int i, int j, int offset) {
        int diff = offset - 1000;

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean result = false;

        // Parse numbers from s1
        int num = 0;
        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            if (!Character.isDigit(s1.charAt(k))) break;

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, offset + num)) {
                result = true;
                break;
            }
        }

        // Parse numbers from s2
        num = 0;
        for (int k = j; !result && k < Math.min(j + 3, s2.length()); k++) {
            if (!Character.isDigit(s2.charAt(k))) break;

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, offset - num)) {
                result = true;
                break;
            }
        }

        // Match letters when diff == 0
        if (!result && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, offset);
        }

        // s1 has extra wildcard characters
        if (!result && diff > 0 &&
            j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, offset - 1);
        }

        // s2 has extra wildcard characters
        if (!result && diff < 0 &&
            i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, offset + 1);
        }

        memo[i][j][offset] = result;
        return result;
    }
}
