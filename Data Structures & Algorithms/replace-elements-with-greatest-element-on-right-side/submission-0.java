class Solution {
    public int[] replaceElements(int[] arr) {
        
        for(int i = 0; i < arr.length; i++){
         int max = -1;
        for(int j = 1 + i; j < arr.length; j++){
         if(arr[j] > max ){
            max = arr[j];
         }
        }
          arr[i] = max;
        }
        return arr;
    }
}

// 2---> [4,5,3,1,2] = 5
// 4---> [5,3,1,2] = 5
// 5---> [3,1,2] = 3
// 3---> [1,2] = 2
// 1---> [2] = 2
//// 2---> [2] = -1


//loop
//compare and contracts
//last digit -1 (int);
//replacing numbers?----> 

