class Solution {
    int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) {
            return false;
        }
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int pu = find(parent, u);
            int pv = find(parent, v);
            if (pu == pv) {
                return false;
            }
            parent[pu] = pv;
        }
        int root = find(parent, 0);
        for (int i = 1; i < V; i++) {
            if (find(parent, i) != root) {
                return false;
            }
        }
        return true;
    }
}