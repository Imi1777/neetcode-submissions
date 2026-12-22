class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer, Integer> seen = new HashMap<>();

    for(int i = 0; i < nums.length; i++){
      int finalNum = target - nums[i];
       if(seen.containsKey(finalNum)){
         return new int[]{seen.get(finalNum), i};
       }
       seen.put(nums[i], i);
    }
    return new int[]{};

    }
    }

