class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
         int i = m - 1;//points the last index without the PHS
         int j = n - 1;//points at the last index
         int x = m + n - 1;//point at the last index with the PHS

         while(j >= 0){
         if(i < 0 || nums1[i] <= nums2[j]){
            nums1[x] = nums2[j];
            j--;
            x--;

         } else {
            nums1[x] = nums1[i];
            i--;
            x--;
            
         }

         }

        }
    }
