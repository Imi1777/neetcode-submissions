class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int f = 0;
        int k = 0;
        int [] newNums = new int[m + n];
       
          
          int i = 0;
          while(i < n && f < m){ 
          if(nums1[f] > nums2[i]){
            newNums[k] = nums2[i];
            k++;
            i++;
          } else {
             newNums[k] = nums1[f];
             k++;
             f++;
          }
        }
        while(f < m){
         newNums[k] = nums1[f];
         f++;
         k++;
        }
        while(i < n){
       newNums[k] = nums2[i];
       i++;
       k++;

        }
        
        for(int j = 0; j < nums1.length; j++ )
          nums1[j] = newNums[j];

    }
}

//m and n contains the numbers of elements in nums1 and 2
//we know nums1 and 2 are allready in order 