class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum = totalSum + nums[i];
        }

        int bestending = nums[0];
        int maxAns = nums[0];
        for (int i = 1; i < n; i++) {
            int v1 = bestending + nums[i];
            int v2 = nums[i];
            bestending = Math.max(v1, v2);
            maxAns = Math.max(bestending, maxAns);
        }

        bestending = nums[0];
        int minAns = nums[0];
        for (int i = 1; i < n; i++) {
            int v1 = bestending + nums[i];
            int v2 = nums[i];
            bestending = Math.min(v1, v2);
            minAns = Math.min(bestending, minAns);
        }

        if (totalSum == minAns) {
            return maxAns;
        }

        return Math.max(maxAns, totalSum - minAns);

    }
}