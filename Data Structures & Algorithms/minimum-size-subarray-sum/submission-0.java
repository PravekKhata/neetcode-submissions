class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        // brute force
        int minSubArrayLen = Integer.MAX_VALUE;
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] >= target) return 1;
            int sumofSubArray = 0;
            for(int j = i; j < nums.length; j++){
                sumofSubArray += nums[j];
                if(sumofSubArray >= target){
                    count ++;
                    minSubArrayLen = Math.min(minSubArrayLen, j - i + 1);
                    break;
                }
            }
        }

        if(count == 0) return 0;

        return minSubArrayLen;
    }
}