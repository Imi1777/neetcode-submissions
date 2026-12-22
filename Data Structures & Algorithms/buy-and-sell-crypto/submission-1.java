class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        for(int i = 0; i < prices.length; i++){
        for(int j = 1 + i; j < prices.length; j++){
          if( prices[j] > prices[i]){
            int profit = prices[j] - prices[i];
            if(profit > max){
              max = profit;
            }
          }
          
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
