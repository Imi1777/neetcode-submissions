class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int trackOne = 0;
        int trackTwo = 0;

        for(int i = 0; i < nums.length; i++){
         if(nums[i] == 1){
           trackOne++;
         }
         if(trackOne > trackTwo){
             trackTwo = trackOne;
        }
        if(nums[i] == 0){
            trackOne = 0; 
         } 
    }
     return trackTwo;
}
}


//working with arrays, give in nums[0,0,0,0,0]
//so max number of 1 that keeps going 

//needs:
//for loop
//return the most 1's
//store the track
//how do we track, by adding +1
//*have two trackers*
//if 0 restart, how? with the other tracker
//compare both tracker and what ever has the most take it
//if and else statments 


//EX: [1,1,0,1,1,1] trackOne = 0; trackTwo = 0;
//trackOne = two
//trackTwo = three, then compare trackOne < trackTwo,
//so return trackTwo