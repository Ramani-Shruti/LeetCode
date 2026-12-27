class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] f = new int[n+2];
        for(int[] b : bookings)
        {
            int first = b[0];
            int last = b[1];
            int s = b[2];
            f[first] += s;
            f[last + 1] -=s;
        }
        for(int i = 1; i < f.length;i++)
        {
            f[i] = f[i] + f[i-1];
        }
        int[] ans = new int[n];
        for(int i = 1;i<=n ;i++)
        {
            ans[i-1] = f[i];
        }
        return ans;

    }
}