class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        // brute force
        int minSubArrayLen = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++){
            
            if(nums[i] >= target) return 1;

            int sumofSubArray = 0;

            for(int j = i; j < nums.length; j++){
                sumofSubArray += nums[j];
                if(sumofSubArray >= target){
                    minSubArrayLen = Math.min(minSubArrayLen, j - i + 1);
                    break;
                }
            }
        }

        return minSubArrayLen == Integer.MAX_VALUE ? 0 : minSubArrayLen;
    }
}