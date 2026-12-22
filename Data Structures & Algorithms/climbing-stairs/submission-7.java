class Solution {
    public int climbStairs(int n) {
     if(n == 1 || n == 2){
        return n;
     }
     
      int one = 1;
      int two = 2;
      int nextnum = one + two; 
       int i = 3;
    while(i <= n){
     nextnum = one + two; 
     one = two;
     two = nextnum;
     i++;
    }
     return two;
    }
}


