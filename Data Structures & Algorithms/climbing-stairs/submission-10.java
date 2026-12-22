class Solution {
    public int climbStairs(int n) {
     int one = 1;
     int two = 2;
     int i = 3;
     int sum = 0;

     if(n == 1 || n == 2){
        return n;
     }

     while (n >= i){
    sum = one + two;
      
      one  = two;
      two = sum;
      
      i++;
     }
     return sum;
    }
}


//intput n = 6
// 1 + 1 + 1 + 1 + 1 + 1 = 6
//1 + 1 + 1 + 1 + 2 = 6
// 2 + 2 + 2 = 6
// 2 + 2 + 1 + 1 = 6