class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int bestEnd = nums[0];
        int max = nums[0];
        int bem = nums[0];
        int min = nums[0];
        int ts = nums[0];
        int n = nums.length;
        for(int i = 1;i<nums.length;i++)
        {
            int v1 = bestEnd + nums[i];
            int v2 = nums[i];
            int v11 = bem + nums[i];

            bestEnd = Math.max(v1,v2);
            max = Math.max(bestEnd, max);
            bem = Math.min(v11,v2);
            min = Math.min(bem,min);
            ts += nums[i];

        }
        if(max < 0)
        {
            return max;
        }
        return Math.max(max,ts - min);
    }
}