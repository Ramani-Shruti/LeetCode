// class Solution {
//     public int maxSubarrayLength(int[] nums, int k) {
//         int low = 0; 
//         HashMap <Integer,Integer> map = new HashMap<>();
//         int ml = 0;
//         for(int i=0;i<nums.length;i++)
//         {
//             map.put(nums[i],map.getOrDefault(nums[i],0) + 1);
//             while(map.get(nums[i]) > k)
//             {
//                 map.put(nums[low] , map.get(nums[low]) - 1 );
//                 low ++;
//             }
//             int l = i - low + 1;
//             ml = Math.max(ml,l);
//         }
//         return ml;
//     }
// }
class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int left=0;
        int right=1;
        int ans=1;
        map.merge(nums[0],1,Integer::sum);
        while(right<nums.length)
        {
            if(map.getOrDefault(nums[right],0)<k)
            {
                map.merge(nums[right],1,Integer::sum);
                ans=Math.max(right-left+1,ans);
                right++;
            }
            else{
                map.computeIfPresent(nums[left], (q, v) -> v > 1 ? v - 1 : null);
                left++;
            }
        }
        return ans;
    }
}