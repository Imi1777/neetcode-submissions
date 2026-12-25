class Solution {
    public boolean hasDuplicate(int[] nums) {
   HashSet<Integer> seen = new HashSet<>();

   for(int i = 0; i < nums.length; i++){
    if(seen.contains(nums[i])){
        return true;
    }
     seen.add(nums[i]);
   }
     return false;
}
}



// appears more than once - keep a track hint: int
//return true if appers more then once
//if not false
//we are giving array
// EX- array: nums = [1, 2, 3, 3] 3 appers more then once so - true
//what do we need: for loop, HashSet, if stamtment