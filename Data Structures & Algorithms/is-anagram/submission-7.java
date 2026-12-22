class Solution {
    public boolean isAnagram(String s, String t) {
    HashMap<Character, Integer> duplicate = new HashMap<>();
    HashMap<Character, Integer> twoDup = new HashMap<>();
    if(s.length() != t.length()){
        return false;
    }

    for(int i = 0; i < s.length(); i++){
      duplicate.put(s.charAt(i),                         duplicate.getOrDefault(s.charAt(i), 0) + 1);

   twoDup.put(t.charAt(i), twoDup.getOrDefault(t.charAt(i), 0) + 1);
    }
    if(duplicate.equals(twoDup)){
        return true;
    }
     return false;
 
    }
}

//need a for loop
//charAt method