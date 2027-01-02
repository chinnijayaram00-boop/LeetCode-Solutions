class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return atMost(arr, r) - atMost(arr, l - 1);
    }

    private int atMost(int[] arr, int limit) {
        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] > limit) {
                left = right + 1;
            }

            count += right - left + 1;
        }

        return count;
    }
}