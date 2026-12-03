
class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int v = adj.size();
        int[] color = new int[v];

        return solve(0, v, adj, m, color);
    }

    boolean solve(int node, int v,
                  ArrayList<ArrayList<Integer>> adj,
                  int m, int[] color) {

        // All vertices are colored
        if (node == v) {
            return true;
        }

        // Try all m colors
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, adj, color, c)) {

                color[node] = c;

                if (solve(node + 1, v, adj, m, color)) {
                    return true;
                }

                // Backtracking
                color[node] = 0;
            }
        }

        return false;
    }

    boolean isSafe(int node,
                   ArrayList<ArrayList<Integer>> adj,
                   int[] color, int c) {

        for (int neighbour : adj.get(node)) {

            if (color[neighbour] == c) {
                return false;
            }
        }

        return true;
    }
}
