class Solution {
    public boolean isAnagram(String s, String t) {
      HashMap<Character, Integer> map = new HashMap<>();  
      HashMap<Character, Integer> map2 = new HashMap<>();  

        for(int i = 0; i < s.length(); i++){

         char c = s.charAt(i);
        map.put(c, map.getOrDefault(c, 0) + 1);
        }
         for(int j = 0; j < t.length(); j++){
         
         char z = t.charAt(j);
         map2.put(z, map2.getOrDefault(z, 0) + 1);

    }

    if(map.equals(map2)){
      return true;
    }
    return false;
}
}

//return true if two strings are anagram
//anagram - same length of the srings and same latters
//two for loops
//compare them 
//return true or false - depending on the outcome 