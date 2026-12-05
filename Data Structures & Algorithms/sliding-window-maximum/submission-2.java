class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        // using heap

        int[] result = new int[nums.length - k + 1];

        // Max Heap: {value, index}
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        for (int right = 0; right < nums.length; right++) {

            // Add current element
            maxHeap.offer(new int[]{nums[right], right});

            // Remove elements outside the current window
            while (maxHeap.peek()[1] <= right - k) {
                maxHeap.poll();
            }

            // Store maximum once the first window is complete
            if (right >= k - 1) {
                result[right - k + 1] = maxHeap.peek()[0];
            }
        }

        return result;
    }
}