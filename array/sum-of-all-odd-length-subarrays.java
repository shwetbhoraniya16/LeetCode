class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int ans = 0;
        int k = 1;
        int n = arr.length;

        while (k <= n) {
            int window = 0;

            for (int i = 0; i < k; i++) {
                window += arr[i];
            }

            ans += window;

            for (int i = 1; i < n - k + 1; i++) {
                window += arr[i + k - 1];
                window -= arr[i - 1];
                ans += window;
            }

            k += 2;
        }

        return ans;
    }
}