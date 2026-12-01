class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;
        int low = 0;
        int high = 0;
        int[] feq = new int[26];
        Arrays.fill(feq, 0);
        int ans = 0;
        for (int i = high; i < s.length(); i++) {
            feq[s.charAt(i) - 'A']++;
            max = Math.max(feq[s.charAt(i) - 'A'], max);
            while ((i - low + 1) - max > k) {

                feq[s.charAt(low) - 'A']--;
                low ++;
            }
            ans = Math.max(ans, i - low + 1);
        }
        return ans;
    }
}