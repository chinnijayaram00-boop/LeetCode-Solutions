# Minimum Lights to Illuminate a Road

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `lights` of length `n`, representing positions 0 through `n - 1` on a road.

For each position `i`:

- If `lights[i] = v`, where `v > 0`, there is a working bulb at position `i` that **illuminates** every position from `max(0, i - v)` to `min(n - 1, i + v)`, inclusive.
- If `lights[i] = 0`, there is no working bulb at position `i`.

A position is **visible** if it is illuminated by **at least** one working bulb.

You may install **additional** bulbs at **any** positions. Each additional bulb installed at position `j` **illuminates** positions from `max(0, j - 1)` to `min(n - 1, j + 1)`, inclusive.

Return the minimum number of additional bulbs required to make **every** position on the road visible.

 

Original
Java
 **Example 1:** 

 **Input:** lights = [0,0,0,0]

 **Output:** 2

 **Explanation:** 

One optimal placement is:

- Install an additional bulb at position 1, illuminating positions `[0, 1, 2]`.
- Install an additional bulb at position 3, illuminating positions `[2, 3]`.

Therefore, the minimum number of additional bulbs required is 2.

 **Example 2:** 

 **Input:** lights = [0,0,0,2,0]

 **Output:** 1

 **Explanation:** 

- Since `lights[3] = 2`, the working bulb at position 3 illuminates positions `[1, 2, 3, 4]`.
- Installing an additional bulb at position 1 illuminates positions `[0, 1, 2]`, making every position visible.
- Therefore, the minimum number of additional bulbs required is 1.

 

 **Constraints:** 

- `1 <= n == lights.length <= 105`
- `0 <= lights[i] <= n`

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 84.00%)  
**Memory:** 193.5 MB (beats 28.00%)  
**Submitted:** 2026-12-28T03:48:46.757Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)