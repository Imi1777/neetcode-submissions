class Solution {
    public int maxSubArray(int[] nums) {
    //track the largets and smalles sum we see
    int maxSum = nums[0];
    int lowSum = nums[0];

    for(int i = 1; i < nums.length; i++){
     int largestSum = lowSum + nums[i];
     
     lowSum = Math.max(nums[i], largestSum);
     maxSum = Math.max(lowSum, maxSum);

    }
        return maxSum;

    }
}


//given array of integers of nums
//currentsum = currentsum + nums[i];
