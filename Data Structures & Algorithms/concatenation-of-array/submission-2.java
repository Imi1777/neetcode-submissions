class Solution {
    public int[] getConcatenation(int[] nums) {
       int [] ans = new int[2 * nums.length]; 
       
       for(int i = 0; i < nums.length; i++){
         ans[i] = nums[i];
       for(int j = i + nums.length; j < ans.length; j++){
        if(ans[i] == nums[i]){
          ans[j] = ans[i];
        }
       }
       }
       return ans;
    }
}

//intger array nums of length n
//ans[0,0,0,0,0,0,0,0]
//we neeed for loop