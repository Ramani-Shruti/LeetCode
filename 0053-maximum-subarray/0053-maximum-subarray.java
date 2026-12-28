class Solution {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++)  
        ans = Math.max(ans, sum = (sum >= 0) ? sum + nums[i] : nums[i]);
        System.gc();             
        return ans;
    }
}