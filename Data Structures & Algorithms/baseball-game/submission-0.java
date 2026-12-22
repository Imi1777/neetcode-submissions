class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer> stack = new Stack<>();
       
        for(int i = 0; i < operations.length; i++){
            if(operations[i].equals("C")){
                stack.pop();  
            }
             else if(operations[i].equals("D")){
                stack.push(stack.peek()* 2);
            }
             else if(operations[i].equals("+")){
                int pop = stack.pop();
                int save = stack.peek();
                stack.push(pop);
                stack.push(pop + save);
        } else {
            int num = Integer.parseInt(operations[i]);
            stack.push(num);
        }
        }

        int total = 0;
        for(int i = 0; i < stack.size(); i++){
          
          total = total + stack.get(i);
        }
    
    return total;

}
}



//keeping socre baseball game (rules): 
//we start with empty [], we are given a list called operations[]
// x - records the new score
// '+' - records the two previous score
//'D' - records the new score that is double the previous
//'C'-
//need a for loop