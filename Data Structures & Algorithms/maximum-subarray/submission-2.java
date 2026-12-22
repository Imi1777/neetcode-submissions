class Solution {
    public int maxSubArray(int[] nums) {
       int currentsum = nums[0];
       int max = nums[0];
       
       for(int i = 1; i < nums.length; i++){
       int sum = currentsum + nums[i];
       
       currentsum = nums[i];

       currentsum = Math.max(sum, nums[i]);
       max = Math.max(max, currentsum);

        
       }
       return max;
       
    }
}


//given array of integers of nums
//currentsum = currentsum + nums[i];
