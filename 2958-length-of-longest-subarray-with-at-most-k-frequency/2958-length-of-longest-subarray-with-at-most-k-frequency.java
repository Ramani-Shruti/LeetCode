class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int low = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int ml = 0;
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (map.get(nums[i]) > k) {
                ml = Math.max(ml, i - low);
                while (map.get(nums[i]) > k) {
                    map.put(nums[low], map.get(nums[low]) - 1);
                    low++;
                }
            }
            ml = Math.max(ml,i - low + 1);

        }
        return ml;
    }
}
// class Solution {
//     public int maxSubarrayLength(int[] nums, int k) 
//     {
//         int n=nums.length;
//         int left=0,right=0;
//         HashMap<Integer,Integer> map=new HashMap<>();
//         int ans=0;
//         while(right<n)
//         {
//             map.put(nums[right],map.getOrDefault(nums[right],0)+1);
//             if(map.get(nums[right])>k)
//             {
//                 ans=(int)Math.max(ans,right-left);
//                 while(map.get(nums[right])>k)
//                 {
//                     map.put(nums[left],map.get(nums[left])-1);
//                     left++;
//                 }
//             }
//             right++;
//         }
//         ans=(int)Math.max(ans,right-left);
//         return ans;
//     }
// }