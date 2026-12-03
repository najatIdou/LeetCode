class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int l=nums.length-1;
        return Math.max(nums[l]*nums[l-1]*nums[l-2], nums[l]*nums[0]*nums[1]);
    }
    /*
     public static int maximumProduct(int[] nums) {
    return combinations(nums, 0, new ArrayList<>());
  }
  private static int combinations(int[] nums, int start, ArrayList<Integer> list) {
    int max= Integer.MIN_VALUE;
        if(list.size()==3){
            if(list.get(0)*list.get(1)*list.get(2) > max){
              max=list.get(0)*list.get(1)*list.get(2);
            }
            return max;
        }
        for (int i = start; i < nums.length; i++) {
            list.add(nums[i]);
            max=Math.max(max,combinations(nums, i + 1, list));
            list.remove(list.size() - 1);
        }
        return max;
  }
    */
}