class Solution {
    public int[] replaceElements(int[] arr) {
    int [] results = new int [arr.length];
     for(int i = 0; i < arr.length; i++){
      int save = -1;
      for(int j = i + 1; j < arr.length; j++){
       if( save < arr[j]){
        save = arr[j];
       } 
      }  
       results[i] = save;
     }
      //return stament
      return results;
    }
}



//arr = [2,4,5,3,1,2]
//

//what we need?
//a for loop two of them
//compare if the number is bigger