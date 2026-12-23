class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int low = 0; 
        HashMap <Integer,Integer> map = new HashMap<>();
        int ml = 0;
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0) + 1);
            while(map.get(nums[i]) > k)
            {
                map.put(nums[low] , map.get(nums[low]) - 1 );
                low ++;
            }
            int l = i - low + 1;
            ml = Math.max(ml,l);
        }
        return ml;
    }
}