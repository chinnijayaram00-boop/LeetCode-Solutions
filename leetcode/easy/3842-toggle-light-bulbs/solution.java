
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] on = new boolean[101];

        // Step 1: Toggle bulb states
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        // Step 2: Collect bulbs that are ON
        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
