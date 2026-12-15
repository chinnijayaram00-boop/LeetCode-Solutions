
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int odd = 0;

        // Count vertices having odd degree
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        // Check connectivity using DFS
        boolean[] visited = new boolean[V];

        int start = -1;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
                break;
            }
        }

        // No edges
        if (start == -1) {
            return 2;
        }

        dfs(start, adj, visited);

        // Check disconnected components
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }

        // Determine Eulerian Path or Circuit
        if (odd == 0) {
            return 2;
        } 
        else if (odd == 2) {
            return 1;
        }

        return 0;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited) {

        visited[node] = true;

        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, adj, visited);
            }
        }
    }
}
