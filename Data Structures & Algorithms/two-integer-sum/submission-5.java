class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> seen = new HashMap <>();
        for(int i = 0; i < nums.length; i++){   
        int remain = target - nums[i];
        if(seen.containsKey(remain)){
            return new int[]{seen.get(remain),i};
        }
          seen.put(nums[i], i);
        }
          return new int[]{};
        }
    }

