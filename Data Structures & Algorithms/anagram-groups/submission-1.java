class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    HashMap<String, ArrayList<String>> seen = new HashMap<>();

     for(int i = 0; i < strs.length; i++) {
      
      char[] letters = strs[i].toCharArray();

      Arrays.sort(letters);

     String key = new String(letters);

     if(seen.containsKey(key)) {
    seen.get(key).add(strs[i]);
    
    } else {
    seen.put(key, new ArrayList<>());
    seen.get(key).add(strs[i]);
     }

     }
      return new ArrayList<>(seen.values());

    }
}
