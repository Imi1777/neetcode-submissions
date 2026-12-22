class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = nums2.length - 1;
        int update = nums1.length - 1;// 2
        int updateSec = m - 1; // 1.
       
        while(j >= 0){
        if(updateSec >= 0 && nums1[updateSec] > nums2[j]){
            nums1[update] = nums1[updateSec];
            updateSec--;
        
        } else {
            nums1[update] = nums2[j];
            j--;
        }
        update--;

        }

    }
}

//m and n contains the numbers of elements in nums1 and 2
//we know nums1 and 2 are allready in order 