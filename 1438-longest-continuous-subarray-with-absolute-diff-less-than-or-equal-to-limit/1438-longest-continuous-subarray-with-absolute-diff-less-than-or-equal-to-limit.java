class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int max = Integer.MIN_VALUE;

        int q1[] = new int[nums.length];
        int[] q2 = new int[nums.length];

        int r1 = 0,r2 = 0;
        int l1 = 0,l2 = 0;

        int j = 0;
        for(int i = 0;i < nums.length;i++){
            while(r1 > l1 && nums[i] >= nums[q1[r1-1]]){
                r1--;
            }
            q1[r1++] = i;

            while(r2 > l2 && nums[i] <= nums[q2[r2-1]]){
                r2--;
            }
            q2[r2++] = i;

            while(Math.abs(nums[q1[l1]] - nums[q2[l2]]) > limit){
                if(q1[l1] == j) l1++;
                if(q2[l2] == j) l2++;
                j++;
            }
            max = Math.max(max,i-j+1);
        }
        return max;
    }
}