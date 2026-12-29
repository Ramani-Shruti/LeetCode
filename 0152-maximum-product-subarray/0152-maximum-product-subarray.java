// class Solution {
//     public int maxProduct(int[] nums) {
//         int res = nums[0];
//         int minend = nums[0];
//         int maxend = nums[0];
//         for(int i = 1; i<nums.length;i++)
//         {
//            int v1 = nums[i];
//            int v2 = minend * nums[i];
//            int v3 = maxend * nums[i];

//            minend = Math.max(v1,Math.max(v2,v3));
//            maxend = Math.min(v1,Math.min(v2,v3));

//            res = Math.max(res,Math.max(maxend,minend));
//         }
//         return res;
//     }
// }
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxi = Integer.MIN_VALUE;
        
        int pref= 1, suff = 1;

        for(int i = 0 ; i < n ; i++ ){
            if(pref == 0 ) pref = 1;
            if(suff == 0 ) suff = 1;
            pref *= nums[i];
            suff *= nums[n-i-1];
            maxi = Math.max(maxi,Math.max(pref,suff));
            
        }
        return maxi;
    }
}