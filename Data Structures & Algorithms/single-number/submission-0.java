class Solution {
    public int singleNumber(int[] nums) {
        int track = 0;

     for(int i = 0; i < nums.length; i++){
        track = nums[i]^track;
     }
     return track;
    }
}
