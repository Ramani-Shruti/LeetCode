class Solution {
    public int totalFruit(int[] fruits) {
        int[] f = new int[fruits.length];
        int low = 0;
        int maxLength = 0;
        int distinct = 0;
        for (int i = 0; i < fruits.length; i++) {
            if (f[fruits[i]] == 0) {
                distinct++;
            }
            f[fruits[i]]++;

            while (distinct > 2) {
                f[fruits[low]]--;
                if (f[fruits[low]] == 0) {
                    distinct--;
                }
                low++;
            }
            int length = i - low + 1;
            maxLength = Math.max(maxLength, length);

        }
        return maxLength;

    }
}