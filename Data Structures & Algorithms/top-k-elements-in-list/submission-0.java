class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> seen = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            seen.put(nums[i], seen.getOrDefault(nums[i], 0) +1);
        }

        ArrayList<Integer> outPut = new ArrayList<>(seen.keySet());
       outPut.sort((a,b ) -> seen.get(b) - seen.get(a));
       int [] results = new int [k];
        
        for(int j = 0; j < k; j++){
         results[j] = outPut.get(j);
         
        }
        return results;
    }
}
