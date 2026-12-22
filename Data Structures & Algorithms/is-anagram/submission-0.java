class Solution {
    public boolean isAnagram(String s, String t) {
    
    //will use a for loop?
    //compare s and t using if and else, maybe use == method
    // will return true or false
    // will need a length of a string (n)
   
    if(s.length() != t.length()){
        return false;
    }

    int count [] = new int [26];
    for(int i = 0; i < s.length(); i++){
    count[s.charAt(i) - 'a']++; // will incrmeant 
    count[t.charAt(i) - 'a']--; // will dicrmeant 

    }

    for(int i = 0; i < count.length; i++){
     if(count[i] != 0){
        return false;
     }

    
    }

 return true;

    }
}

