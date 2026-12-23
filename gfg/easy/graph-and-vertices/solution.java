class Solution {
    static long count(int n) {
        long edges = (long) n * (n - 1) / 2;
        return 1L << edges;
    }
}
