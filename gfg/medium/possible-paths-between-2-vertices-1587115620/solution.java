class Solution {
    static final int MOD = 1000000007;
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] indegree = new int[n];
        long[] dp = new long[n];
        for (int i = 0; i < n; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        dp[u] = 1;
        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int node : adj.get(curr)) {
                dp[node] = (dp[node] + dp[curr]) % MOD;
                indegree[node]--;
                if (indegree[node] == 0) {
                    q.add(node);
                }
            }
        }
        return (int) dp[v]; 
    }
}