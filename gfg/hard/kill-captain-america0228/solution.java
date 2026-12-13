class Solution {
    int reachableRooms(int n, int gates[][]) {
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] rev = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            rev[v].add(u);
        }
        boolean[] visited = new boolean[n + 1];
        int[] order = new int[n];
        int[] next = new int[n + 1];
        int[] stack = new int[n];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (visited[i]) continue;
            int top = 0;
            stack[top++] = i;
            visited[i] = true;
            while (top > 0) {
                int u = stack[top - 1];
                if (next[u] < adj[u].size()) {
                    int v = adj[u].get(next[u]++);
                    if (!visited[v]) {
                        visited[v] = true;
                        stack[top++] = v;
                    }
                }
                else {
                    order[idx++] = u;
                    top--;
                }
            }
        }
        int[] comp = new int[n + 1];
        Arrays.fill(comp, -1);
        int[] size = new int[n];
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            int start = order[i];
            if (comp[start] != -1) continue;
            int top = 0;
            stack[top++] = start;
            comp[start] = count;
            while (top > 0) {
                int u = stack[--top];
                size[count]++;
                for (int v : rev[u]) {
                    if (comp[v] == -1) {
                        comp[v] = count;
                        stack[top++] = v;
                    }
                }
            }
            count++;
        }
        boolean[] hasOutgoing = new boolean[count];
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];
            if (comp[u] != comp[v]) {
                hasOutgoing[comp[u]] = true;
            }
        }
        int sinkCount = 0;
        int answer = 0;
        for (int i = 0; i < count; i++) {
            if (!hasOutgoing[i]) {
                sinkCount++;
                answer = size[i];
            }
        }
        return sinkCount == 1 ? answer : 0;
    }
}