class Solution {
    public int calPoints(String[] operations) {
    Stack<Integer> seen = new Stack<>();
    
   //  if(operations[i].isEmpty()){
        //return 0;
    // }
     int mainSum = 0;
   
    for(int i = 0; i < operations.length; i++){
   

     
     if(!operations[i].equals("+") &&!operations[i].equals("D")&&!operations[i].equals("C")){
        int x = Integer.parseInt(operations[i]);
        seen.push(x);
     } else if(operations[i].equals("+")){
        int sumOne = seen.pop();
        int sumTwo = seen.peek();
        int finalSum = sumOne + sumTwo;
        seen.push(sumOne);
        seen.push(finalSum);
     } else if(operations[i].equals("D")){
        int theOne = seen.peek();
        int sumTwo = 2 * theOne;
        seen.push(sumTwo);
     } else if (operations[i].equals("C")){
        seen.pop();
     }

    }
     for(int j = 0; j < seen.size(); j++){
         mainSum += seen.get(j);
     }
     return mainSum;

    }
}


//