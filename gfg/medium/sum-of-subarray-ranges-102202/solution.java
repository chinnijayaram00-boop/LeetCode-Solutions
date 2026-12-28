
class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;

        int[] left = new int[n];
        int[] right = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        // Contribution as minimum
        // Previous Smaller Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next Smaller Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            sumMin += (long) arr[i] * (i - left[i]) * (right[i] - i);
        }

        st.clear();

        // Contribution as maximum
        // Previous Greater Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next Greater Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            sumMax += (long) arr[i] * (i - left[i]) * (right[i] - i);
        }

        return (int) (sumMax - sumMin);
    }
}
