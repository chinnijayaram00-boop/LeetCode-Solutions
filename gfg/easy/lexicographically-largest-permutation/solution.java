
import java.util.*;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> deque = new LinkedList<>();

        for (int num : arr) {
            if (deque.isEmpty() || num >= deque.peekFirst()) {
                deque.addFirst(num);
            } else {
                deque.addLast(num);
            }
        }

        return new ArrayList<>(deque);
    }
}
