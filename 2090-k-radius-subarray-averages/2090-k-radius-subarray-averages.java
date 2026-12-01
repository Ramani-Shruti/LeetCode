class Solution {
    public int[] getAverages(int[] nums, int k) {
        int res[] = new int[nums.length];
        Arrays.fill(res,-1);
        int idk = k * 2 + 1;
        long sum = 0;
        if(idk > nums.length)
        {
            return res;
        }
        for(int i=0;i<idk;i++)
        {
            sum += nums[i];
        }
        res[k] = (int) (sum / idk);
        for(int i = idk ;i<nums.length;i++)
        {
            sum += nums[i] - nums [i-idk];
            res[++k] = (int) (sum/idk);
        }
        return res;

    }
}