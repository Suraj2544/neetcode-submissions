class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int sum=0;
        int left=0;
        int minval=Integer.MAX_VALUE;
        for(int right=0;right<n;right++){
            sum += nums[right];
            while(sum >= target){
                int currentLength=right-left+1;
                minval=Math.min(currentLength,minval);
                sum -= nums[left];
                left++;
            }
        }
        return minval == Integer.MAX_VALUE ? 0 : minval;
    }
}