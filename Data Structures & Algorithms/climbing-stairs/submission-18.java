class Solution {
    public int climbStairs(int n) {
        int one = 1;
        int two = 2;

        if(n == 1){
           return 1; 
        }

        if(n == 2){
            return 2;
        }
      
       for(int i = 3; i <= n; i++){
        int finalAns = one + two;
        one = two;
        two = finalAns;
       }
       return two;

    }
}
