
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing lights
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        // Step 2: Sentinel to handle trailing unlit positions
        diff[n]++;

        // Step 3: Calculate minimum additional lights
        int coverage = 0;
        int unlitCount = 0;
        int answer = 0;

        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                // Each new light covers up to 3 positions
                answer += (unlitCount + 2) / 3;
                unlitCount = 0;
            } else {
                unlitCount++;
            }
        }

        return answer;
    }
}
