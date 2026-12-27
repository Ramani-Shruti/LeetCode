class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] chnage = new int[1001];

        for(int[] trip :trips)
        {
            int p = trip[0];
            int from = trip[1];
            int to = trip[2];
            chnage[from] += p ;
            chnage[to] -=p;
        }
        int cp = 0;
        for(int i = 0;i<chnage.length;i++)
        {
            cp += chnage[i];
            if(cp>capacity)
            {
                return false;
            }
        }
        return true;
    }
}