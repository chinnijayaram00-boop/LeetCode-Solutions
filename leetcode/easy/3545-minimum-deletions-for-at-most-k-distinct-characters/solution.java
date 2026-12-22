
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Collect frequencies of distinct characters
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // If distinct characters <= k
        if (list.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;
        int remove = list.size() - k;

        // Delete least frequent characters
        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
