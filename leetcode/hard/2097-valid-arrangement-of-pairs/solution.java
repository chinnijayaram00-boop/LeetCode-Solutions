class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<int[]> res = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer,Integer> in = new HashMap<>();
        Map<Integer,Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);

            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1],0) + 1);
        }
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.getOrDefault(node,0) - in.getOrDefault(node,0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(res);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) 
            ans[i] = res.get(i);

        return ans;
    }
        private void dfs(int u) {
            Deque<Integer> edges = graph.get(u);
            while(edges != null && ! edges.isEmpty()){
                int v = edges.pollFirst();
                dfs(v);
                res.add(new int[]{u,v});
            }
        }
}