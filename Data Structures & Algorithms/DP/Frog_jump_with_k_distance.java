
// MEMOIZATION APPROACH 
class Solution {

    public int min_energy(int n, int[] dp, int[] heights,int k) {

        if (n == 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int min_energy = Integer.MAX_VALUE;

        for(int j=1;j<=k;j++){
            if(n-j >=0){
                int jump = min_energy(n-j,dp,heights,k) + Math.abs(heights[n] - heights[n-j]);
                min_energy = Math.min(min_energy,jump);
            }

        }

        return dp[n] = min_energy;

    }

    public int frogJump(int[] heights) {

        int n = heights.length;

        if (n == 0) return 0;

        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = -1;
        }

        return min_energy(n - 1, dp, heights);
    }
}

