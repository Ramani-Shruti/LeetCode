class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        Arrays.fill(ans,-1);
        for(int  i= 0; i < n* 2 ; i++)
        {
            int index = i%n;
            while(!st.isEmpty() && nums[index] > nums[st.peek()])
            {
                int in = st.pop();
                ans[in] = nums[index];
            }
            if(i < n)
            {
            st.push(index);

            }
        }
        return ans;
    }
}