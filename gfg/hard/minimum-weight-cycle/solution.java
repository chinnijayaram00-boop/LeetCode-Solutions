
class Solution {

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                int[] dist = new int[n];
                Arrays.fill(dist, Integer.MAX_VALUE);

                PriorityQueue<int[]> pq =
                    new PriorityQueue<>((a, b) -> a[1] - b[1]);

                dist[u] = 0;
                pq.offer(new int[]{u, 0});

                while (!pq.isEmpty()) {
                    int[] curr = pq.poll();

                    int node = curr[0];
                    int d = curr[1];

                    if (d != dist[node]) continue;

                    if (node == v) break;

                    for (ArrayList<Integer> e : adj.get(node)) {
                        int next = e.get(0);
                        int wt = e.get(1);

                        // Skip the selected undirected edge
                        if ((node == u && next == v && wt == w) ||
                            (node == v && next == u && wt == w)) {
                            continue;
                        }

                        if (dist[next] > d + wt) {
                            dist[next] = d + wt;
                            pq.offer(new int[]{next, dist[next]});
                        }
                    }
                }

                if (dist[v] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dist[v] + w);
                }
            }
        }

        return ans;
    }
}
