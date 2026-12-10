
class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size(), ans = Integer.MAX_VALUE;

        for (int s = 0; s < n; s++) {
            int[] d = new int[n], p = new int[n];
            Arrays.fill(d, -1);
            Arrays.fill(p, -1);

            Queue<Integer> q = new LinkedList<>();
            q.add(s);
            d[s] = 0;

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    if (d[v] == -1) {
                        d[v] = d[u] + 1;
                        p[v] = u;
                        q.add(v);
                    } 
                    else if (p[u] != v) {
                        ans = Math.min(ans, d[u] + d[v] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
