class Solution {
    public int[] replaceElements(int[] arr) {
        int[] result = new int[arr.length];
        
        for(int i = 0; i < arr.length; i++){
         int greatest = -1;
         for(int j = i + 1; j < arr.length; j++){
            if(arr[j] > greatest){
              greatest = arr[j];
            }
         }   
          result[i] = greatest;
        }
      return result;
    }
}

//I am given arr[0,0,0,0,0]
//among the right side replace the greatest value
//at the end replace -1
//return array

//Input: arr = [2,4,5,3,1,2]
//[5,4,5,3,1,2] ----[5,5,5,3,1,2] --[5,5,3,3,1,2] -[5,5,3,2,1,2]
//[5,5,3,2,2,1] --- [5,5,3,2,2,-1]

//what we need: 
//for loop
//== and != signs
//replace -1 at the end 
//return statment at the end(array)
//maybe a new array[]