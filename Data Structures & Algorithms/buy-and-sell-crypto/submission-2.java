class Solution {
    public int maxProfit(int[] prices) {
     int lowPrice = prices[0];
     int max = 0;

     for(int i = 1; i < prices.length; i++){
     if(lowPrice > prices[i]){
       lowPrice = prices[i];
     } else {
        int profit = prices[i] - lowPrice;
        max = Math.max(profit, max);
     }
       
     }
      return max;
 
    }
}
//given integer prices 


//idea:
//if I a


//what we need:
//if statments 2x <, >
//we loop through the inputs for loops
//if statments 2x <, >
//int variable = bigger - smalller
//n^2(0)

//return max proft
