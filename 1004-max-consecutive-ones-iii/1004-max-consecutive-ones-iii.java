class Solution {
    public int longestOnes(int[] nums, int k) {
        int f0 = 0;
        int maxLength = 0;
        int low = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                f0++;
            }
            while (f0 > k) {
                if (nums[low] == 0) {
                    f0--;

                }
                low++;
            }
            int l = i - low + 1;
            maxLength = Math.max(maxLength, l);

        }
        return maxLength;
    }
}