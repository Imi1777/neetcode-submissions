class Solution {
    public int removeElement(int[] nums, int val) {
     int k = 0;
     for(int i = 0; i < nums.length; i++){
      if(nums[i] != val){
        nums[k] = nums[i];
        k++;
      }
     }
      return k;
    }
}

//nums = [0,0,0,0,0] and integer val(just numbers)
//EX --> [2,4,7,8,2] and val = 2 == [4,7,8] 
//k=3 nums = [4,7,8,__,__]

//We need to know:
// we are given nums and val
// will have to create k(return the size of the array)
//make a for loop
//