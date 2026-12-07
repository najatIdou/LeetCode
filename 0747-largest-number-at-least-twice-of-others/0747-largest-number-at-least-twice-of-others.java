class Solution {
    public int dominantIndex(int[] nums) {
        int large =nums[0];
        int index=0;
        for ( int i = 0; i < nums.length; i++){
        if(nums[i]>large){
            large=nums[i];index=i;
        }
        }
        for(int i=0; i<nums.length; i++){
        if(i==index)continue;
        if(large<nums[i]*2){
        return -1;
        }
        }
        return index;
        }
}