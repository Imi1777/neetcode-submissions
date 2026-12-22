class Solution {
    public int[] getConcatenation(int[] nums) {
        int [] ans = new int[2* nums.length];

        for(int i = 0; i < nums.length; i++){
         ans[i] = nums[i];
         ans[i + nums.length] = nums[i];
        }
        return ans;
    }
}

//we are given an array[0,0,0,0,0] - nums(length)
//creat new name ans - of length of 2n(2*n)\


//what do we need:
// a loop
//== and !=
// we need times *