class Solution {
    public int majorityElement(int[] nums) {
        int cd = -1;
        int vote = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if( cd == nums[i]){
                vote++;
            }else{
                if(vote == 0){
                    cd = nums[i];
                    vote = 1;
                }else{
                    vote--;
                }
            }
        }
        return cd;
    }
}