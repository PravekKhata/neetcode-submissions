class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        //using sliding window
        int l = 0, total = 0;
        int minSubArrayLen = Integer.MAX_VALUE;

        for(int r = 0; r < nums.length; r++){
            total += nums[r];

            while(total >= target){
                minSubArrayLen = Math.min(minSubArrayLen, r - l  + 1);
                total -= nums[l];
                l++;
            }
        }

        return minSubArrayLen == Integer.MAX_VALUE? 0 : minSubArrayLen;
    }
}