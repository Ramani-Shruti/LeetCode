class Solution {
    public int partitionString(String s) {
        int[] f = new int[26];
        int count = 1;
        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            if (f[index] > 0) {
                count++;
                f = new int[26];
            }
            f[index]++;
        }
        return count;
    }
}