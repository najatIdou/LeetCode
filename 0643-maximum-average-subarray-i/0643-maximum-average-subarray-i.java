class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i=0, j=0, number=1;
        double sum=nums[i],avg=Integer.MIN_VALUE;
        while(j+k <= nums.length){
            if(number!=k){
              i++;
              sum+=nums[i];
              number++;
            }else{
              if((sum/k)>avg){
                avg=sum/k;
              }
              if (j + k == nums.length) {
                break;
              }
              sum = sum - nums[j] + nums[j + k];
              j++;
              i=j;
            }
        }
        return avg;
    }
}