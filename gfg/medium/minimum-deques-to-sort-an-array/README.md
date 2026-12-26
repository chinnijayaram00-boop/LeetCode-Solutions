# minimum-deques-to-sort-an-array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.24 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T02:34:11.169Z  

```java
import java.util.*;

class GFG {

    static int minDeques(int[] arr)
    {

        int n = arr.length;

        // Store front and back elements of all active
        // deques
        ArrayList<Integer> fronts = new ArrayList<>();
        ArrayList<Integer> backs = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            boolean inserted = false;

            // Try to place current element at front of some
            // deque
            for (int j = 0; j < fronts.size(); j++) {

                // If arr[i] < fronts[j], it's a potential
                // front
                if (arr[i] < fronts.get(j)) {
                    boolean valid = true;

                    // Check all elements between i and j in
                    // original array
                    for (int k = i + 1; k < n; k++) {
                        if (arr[k] > arr[i]
                            && arr[k] < fronts.get(j)) {
                            valid = false;
                            break;
                        }
                    }

                    // Valid front insertion
                    if (valid) {
                        fronts.set(j, arr[i]);
                        inserted = true;
                        break;
                    }
                }
            }

            // Try to place current element at back of some
            // deque
            if (!inserted) {
                for (int j = 0; j < backs.size(); j++) {

                    // If arr[i] > backs[j], it's a
                    // potential back
                    if (arr[i] > backs.get(j)) {
                        boolean valid = true;

                        // Check all elements between i and
                        // j in original array
                        for (int k = i + 1; k < n; k++) {
                            if (arr[k] < arr[i]
                                && arr[k] > backs.get(j)) {
                                valid = false;
                                break;
                            }
                        }

                        // Valid back insertion
                        if (valid) {
                            backs.set(j, arr[i]);
                            inserted = true;
                            break;
                        }
                    }
                }
            }

            // If not inserted into any existing deque,
            // start a new one
            if (!inserted) {
                fronts.add(arr[i]);
                backs.add(arr[i]);
            }
        }

        return fronts.size();
    }

    public static void main(String[] args)
    {
        int[] arr = { 3, 6, 0, 9, 5, 4 };

        System.out.print(minDeques(arr));
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1)