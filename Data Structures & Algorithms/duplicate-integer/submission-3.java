class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i = 0; i < nums.length; i++){
        for(int j = i + 1; j < nums.length; j++){
          if(nums[i] == nums[j]){
            return true;
          }  
        }    
        }
        return false;
    }
}

//we are given nums of arrays[0,0,0,0]
//if an index has the same number as another index return true
//else false

//Tools we need:
//a for loop (two loops?)
//true and false statment
//