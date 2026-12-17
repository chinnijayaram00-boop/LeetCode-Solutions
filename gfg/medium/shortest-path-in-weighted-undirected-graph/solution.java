
class Solution {
    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src, int dest) {

        int V = adj.size();

        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        // Dijkstra from destination
        dist[dest] = 0;
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            long d = curr[0];
            int u = (int) curr[1];

            if (d > dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int wt = edge.get(1);

                if (dist[v] > d + wt) {
                    dist[v] = d + wt;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        // If destination is unreachable
        if (dist[src] == Long.MAX_VALUE) {
            ArrayList<Integer> ans = new ArrayList<>();
            ans.add(-1);
            return ans;
        }

        // Construct lexicographically smallest shortest path
        ArrayList<Integer> path = new ArrayList<>();

        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int nextVertex = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int next = edge.get(0);
                int wt = edge.get(1);

                if (dist[curr] == dist[next] + wt) {
                    nextVertex = Math.min(nextVertex, next);
                }
            }

            curr = nextVertex;
            path.add(curr);
        }

        return path;
    }
}
