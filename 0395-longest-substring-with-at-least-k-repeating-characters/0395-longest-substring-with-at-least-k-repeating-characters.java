class Solution {
    public int longestSubstring(String s, int k) {
        if (s == null || s.length() == 0 || k <= 0) {
            return 0;
        }
        return helper(s, 0, s.length(), k);
    }

    private int helper(String s, int start, int end, int k) {

        if (end - start < k) {
            return 0;
        }
        // frequency count for the currunt substring
        int[] feq = new int[26];
        for (int i = start; i < end; i++) {
            feq[s.charAt(i) - 'a']++;
        }
        for (int i = start; i < end; i++) 
        {
            if (feq[s.charAt(i) - 'a'] < k) {
                int next = i + 1;
                while (next < end && feq[s.charAt(next) - 'a'] < k) {
                    next++;
                }
                return Math.max(helper(s, start, i, k), helper(s,next, end, k));
            }
        }
        return end - start;

    }
}