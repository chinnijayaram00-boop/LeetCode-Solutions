class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) dfs(i, adj, vis, st);
        }

        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < V; i++)
            rev.add(new ArrayList<>());

        for (int i = 0; i < V; i++) {
            for (int j : adj.get(i)) {
                rev.get(j).add(i);
            }
        }

        Arrays.fill(vis, false);
        int count = 0;

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                dfs2(node, rev, vis);
                count++;
            }
        }

        return count;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] vis, Stack<Integer> st) {
        vis[node] = true;

        for (int x : adj.get(node)) {
            if (!vis[x]) dfs(x, adj, vis, st);
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> rev,
              boolean[] vis) {
        vis[node] = true;

        for (int x : rev.get(node)) {
            if (!vis[x]) dfs2(x, rev, vis);
        }
    }
}