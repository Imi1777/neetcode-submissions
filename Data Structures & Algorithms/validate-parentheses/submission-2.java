class Solution {
    public boolean isValid(String s) {
      Stack<Character> seen = new Stack<>();
      
      for(int i = 0; i < s.length(); i++){
        if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) ==  '['){
            seen.push(s.charAt(i));

        } else if(seen.isEmpty()){
            return false;
        }

        else if(s.charAt(i) == ')' && seen.peek() == '(' || s.charAt(i) == '}' && seen.peek() == '{' || s.charAt(i) == ']' && seen.peek() == '[')
            seen.pop();
         else {
            return false;
        }
       
      }
      return seen.isEmpty();
      
}
}

