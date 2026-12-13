
class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] time = new int[n];

        int ans = -1;
        int timer = 1;

        for (int i = 0; i < n; i++) {

            if (visited[i]) continue;

            int node = i;
            int startTime = timer;

            while (node != -1 && !visited[node]) {
                visited[node] = true;
                time[node] = timer++;

                node = adj.get(node).isEmpty()
                       ? -1
                       : adj.get(node).get(0);
            }

            // Check whether the visited node belongs
            // to the current traversal.
            if (node != -1 && time[node] >= startTime) {
                ans = Math.max(ans, timer - time[node]);
            }
        }

        return ans;
    }
}
