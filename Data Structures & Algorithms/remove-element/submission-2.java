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


//given [0,0,0,0,0] arrays and int val(numbers)
//so if val == nums remove that same number
//what ever is the leftover return the index of the numbers in nums
//ex nums[1,2,3,4,5] return = 5, do not return 1,2,3,4,5 X
//so the nums not equal to val have them as K; int k = 0
//return k

//what do we need:
//a for loop
//an int K that contain the elements not equal to val
//return statement at the end
//true and false statments such as ==,!= 
//


//ideas:
//how do we remove - ==,!= 