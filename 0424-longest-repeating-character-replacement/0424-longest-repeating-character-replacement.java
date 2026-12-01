class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;
        int low = 0;
        int[] feq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int ri = s.charAt(i) - 'A';
            feq[ri]++;
            max = Math.max(feq[ri], max);
            while ((i - low + 1) - max > k) {

                feq[s.charAt(low) - 'A']--;
                low ++;
            }
        }
        return s.length()-low;
    }
}