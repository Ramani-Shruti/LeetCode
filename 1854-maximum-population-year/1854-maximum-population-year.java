class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] diff = new int[101];
        for (int[] p : logs) {
            int b = p[0];
            int d = p[1];
            diff[b - 1950] += 1;
            diff[d - 1950] -= 1;
        }
        int maxY = 1950;
        int mp = diff[0];
        for (int i = 1; i < diff.length; i++) {
            diff[i] += diff[i - 1];
            if(diff[i] > mp)
            {
                mp = diff[i];
                maxY = i + 1950;
            }
        }
        return maxY;
    }
}