class Solution {
    public boolean hasDuplicate(int[] nums) {
     //will creat new hashset to store the seen numbers
     HashSet<Integer> seen = new HashSet<>();

     // will loop through in each numbers in array
     for(int num : nums) {
        //will check if the number is seen
        if(seen.contains(num)){
        return true;
        } else{
        // 
        seen.add(num);
        }
     }

     return false;
    }
}