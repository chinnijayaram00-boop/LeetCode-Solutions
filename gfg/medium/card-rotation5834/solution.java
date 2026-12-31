import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        ArrayList<Integer> result = new ArrayList<>(
            Collections.nCopies(n, 0)
        );

        int[] bit = new int[n + 1];

        // Initialize Fenwick Tree with all positions available
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        int pos = 0;

        for (int card = 1; card <= n; card++) {
            // Move (card) positions forward among available slots
            pos = (pos + card) % (n - card + 1);

            int idx = findKth(bit, pos + 1, n);

            result.set(idx - 1, card);

            // Remove this position from available slots
            update(bit, idx, -1, n);
        }

        return result;
    }

    // Fenwick Tree update
    private void update(int[] bit, int idx, int val, int n) {
        while (idx <= n) {
            bit[idx] += val;
            idx += idx & -idx;
        }
    }

    // Find kth available position
    private int findKth(int[] bit, int k, int n) {
        int idx = 0;

        int mask = Integer.highestOneBit(n);

        while (mask > 0) {
            int next = idx + mask;

            if (next <= n && bit[next] < k) {
                idx = next;
                k -= bit[next];
            }

            mask >>= 1;
        }

        return idx + 1;
    }
}