class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int low = 0;
        int high = 0;
        int count = 0;
        int p = 1;
        while(high < nums.length)
        {
            p = p * nums[high];
            while(low <= high && p>=k)
            {
                p = p / nums[low];
                low++;
            }
            count += high - low + 1;
            high++;
        }
        return count;
    }
}