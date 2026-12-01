
class Solution {

    private int solve(String s, int start, int end, int k) {

        // Base case
        if (end - start + 1 < k) {
            return 0;
        }

        // Count frequencies
        int[] freq = new int[26];

        for (int i = start; i <= end; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Find bad character
        for (int i = start; i <= end; i++) {

            if (freq[s.charAt(i) - 'a'] < k) {

                int left = solve(s, start, i - 1, k);

                int right = solve(s, i + 1, end, k);

                return Math.max(left, right);
            }
        }

        // Entire substring is valid
        return end - start + 1;
    }

    public int longestSubstring(String s, int k) {
        return solve(s, 0, s.length() - 1, k);
    }
}
