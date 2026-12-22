class Solution {
    public int search(int[] nums, int target) {
     int left = 0;
     int right = nums.length - 1;

   
        while(left <= right){
        int mid = left + (right - left) / 2;
         if(nums[mid] == target){
             return mid;
         } else if (nums[mid] < target){
             left = mid + 1;
         } else {
            right = mid - 1;
         }
        } 
      return -1; 

    }
}


//have an array of unique numbers that are not duplicate - nums
//given target Integer
//return the  index if you find it, if not return -1

//what we need:
//a for loop
//if statements
//retuns
//Integer

//[-1,0,2,4,6,8]
