class Solution {
    public int climbStairs(int n) {
        int one = 1;
        int two = 2;
        if(n == 1){
         return one;  
        }
        if(n == 2){
         return two;
        }
        int i = 3;
        while(i <= n){
         int num = one + two;
         one = two;
         two = num;
         i++;
        }
        return two;

        }
    }

