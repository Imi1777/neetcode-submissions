class Solution {
    public boolean isAnagram(String s, String t) {
      HashMap<Character, Integer> map = new HashMap<>();
      
      if(s.length() != t.length()){
        return false;
      }
      for(int i = 0; i < s.length(); i++){
        char c = s.charAt(i);
        if(map.containsKey(c)){
         map.put(c, map.get(c) + 1);
        } else {
            map.put(c, 1);
        }
      }
      for(int j = 0; j < t.length(); j++){
        char q = t.charAt(j);
        if(map.containsKey(q)){
          map.put(q, map.get(q) - 1);
        } else {
            return false;
        }
      }
      for( char x : map.keySet()){
        if(map.get(x) != 0){
            return false;
        }
      }
      return true;
    }
}

//need a for loop
//charAt method