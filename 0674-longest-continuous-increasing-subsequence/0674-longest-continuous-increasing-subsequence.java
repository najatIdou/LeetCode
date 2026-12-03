class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int i=0, j=i+1, count=1, max=1;
        while(i<j && j<nums.length){
            for(j=i+1; j<nums.length; j++){
                if(nums[i]<nums[j]){
                    count++;
                    i=j;
                }else{
                  i=j;
                  if(count>max)max=count;
                  count=1;
                }
            }
        }
        if(count>max)max=count;
        return max;
    }
}