
import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;
        int totalTime = 0;

        while (n > 3) {
            // Strategy 1:
            // Fastest two cross, fastest returns,
            // slowest two cross, second fastest returns
            int option1 = times[0] + 2 * times[1] + times[n - 1];

            // Strategy 2:
            // Fastest crosses with slowest,
            // fastest returns, fastest crosses with second slowest
            int option2 = 2 * times[0] + times[n - 2] + times[n - 1];

            totalTime += Math.min(option1, option2);

            n -= 2;
        }

        // Handle remaining people
        if (n == 3) {
            totalTime += times[0] + times[1] + times[2];
        } 
        else if (n == 2) {
            totalTime += times[1];
        } 
        else if (n == 1) {
            totalTime += times[0];
        }

        return totalTime;
    }
}
