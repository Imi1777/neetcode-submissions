class Solution {
    public int maxSubArray(int[] nums) {
       int currentsum = nums[0];
       int max = nums[0];

       for(int i = 1; i < nums.length; i++){
       
       if(currentsum + nums[i] < nums[i]){
        currentsum = nums[i];
       } else {
        currentsum = currentsum + nums[i];
       }
       max = Math.max(currentsum, max);

       } 
       return max;
    }
}


//given array of integers of nums
//currentsum = currentsum + nums[i];

//if 8 < nums[i]; then keep adding
//else start all over 