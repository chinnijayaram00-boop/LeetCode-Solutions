import java.util.*;

class Solution {
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;

        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++)
            fact[i] = fact[i - 1] * i;

        int[] davernolix = nums.clone();

        int total = fact[n];
        long[] dist = new long[total];
        Arrays.fill(dist, Long.MAX_VALUE);

        int start = rank(davernolix, fact);
        int[] target = new int[n];

        for (int i = 0; i < n; i++)
            target[i] = i;

        int end = rank(target, fact);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        dist[start] = 0;
        pq.offer(new long[]{0, start});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int state = (int) cur[1];

            if (d != dist[state]) continue;
            if (state == end) return (int) d;

            int[] arr = unrank(state, n, fact);

            for (int j = 0; j < pre.length; j++) {
                int[] next = arr.clone();

                int l = 0, r = pre[j] - 1;
                while (l < r) {
                    int t = next[l];
                    next[l++] = next[r];
                    next[r--] = t;
                }

                int nr = rank(next, fact);
                long nd = d + cost[j];

                if (nd < dist[nr]) {
                    dist[nr] = nd;
                    pq.offer(new long[]{nd, nr});
                }
            }
        }

        return -1;
    }

    private int rank(int[] a, int[] fact) {
        int res = 0;
        int n = a.length;

        for (int i = 0; i < n; i++) {
            int smaller = 0;
            for (int j = i + 1; j < n; j++)
                if (a[j] < a[i]) smaller++;

            res += smaller * fact[n - 1 - i];
        }
        return res;
    }

    private int[] unrank(int x, int n, int[] fact) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(i);

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            int f = fact[n - 1 - i];
            int idx = x / f;
            x %= f;
            a[i] = list.remove(idx);
        }

        return a;
    }
}