class Solution {
    public ArrayList<ArrayList<Integer>> findInOutDegree(int V, int[][] edges) {
        //   code here
        int[] in = new int[V];
        int[] out = new int[V];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            out[u]++;
            in[v]++;
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            ArrayList<Integer> list = new ArrayList<>();
            list.add(in[i]);
            list.add(out[i]);
            ans.add(list);
        }
        return ans;
    }
}
