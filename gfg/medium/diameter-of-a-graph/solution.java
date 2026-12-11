
class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        // First BFS: find farthest node from node 0
        int[] first = bfs(0, adj);

        int farthest = first[0];

        // Second BFS: find diameter from farthest node
        int[] second = bfs(farthest, adj);

        return second[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] dist = new int[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthest = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    dist[neighbor] = dist[node] + 1;

                    queue.offer(neighbor);

                    if (dist[neighbor] > maxDist) {
                        maxDist = dist[neighbor];
                        farthest = neighbor;
                    }
                }
            }
        }

        return new int[]{farthest, maxDist};
    }
}
