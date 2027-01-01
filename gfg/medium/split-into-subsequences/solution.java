
import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int num : arr) {
            int low = 0;
            int high = tails.size();

            // Find first element strictly greater than num
            while (low < high) {
                int mid = low + (high - low) / 2;

                if (tails.get(mid) <= num) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            if (low == tails.size()) {
                tails.add(num);
            } else {
                tails.set(low, num);
            }
        }

        return tails.size();
    }
}
