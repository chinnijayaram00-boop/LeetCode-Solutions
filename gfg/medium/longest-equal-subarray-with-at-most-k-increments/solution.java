
import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int maxLen = 0;
        long sum = 0;

        Deque<Integer> deque = new ArrayDeque<>();

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] < arr[right]) {
                deque.pollLast();
            }

            deque.offerLast(right);

            while (left <= right) {
                int maxElement = arr[deque.peekFirst()];
                int len = right - left + 1;

                long cost = (long) maxElement * len - sum;

                if (cost <= k) {
                    break;
                }

                sum -= arr[left];

                if (deque.peekFirst() == left) {
                    deque.pollFirst();
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
