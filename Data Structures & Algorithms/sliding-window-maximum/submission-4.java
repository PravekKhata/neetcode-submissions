class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // Calculate prefix maximums within each block
        for (int i = 0; i < n; i++) {

            if (i % k == 0) {
                leftMax[i] = nums[i];
            } else {
                leftMax[i] = Math.max(leftMax[i - 1], nums[i]);
            }
        }

        // Calculate suffix maximums within each block
        for (int i = n - 1; i >= 0; i--) {

            if (i == n - 1 || (i + 1) % k == 0) {
                rightMax[i] = nums[i];
            } else {
                rightMax[i] = Math.max(rightMax[i + 1], nums[i]);
            }
        }

        // Calculate maximum for every window
        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            result[i] = Math.max(
                rightMax[i],
                leftMax[i + k - 1]
            );
        }

        return result;
    }
}