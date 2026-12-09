
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] can = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            can[i][i] = true;
        }

        // Only direct replacements are allowed
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (!can[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
