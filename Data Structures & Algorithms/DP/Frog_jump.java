// MEMOIZATION APPROACH 
class Solution {

    public int min_energy(int n, int[] dp, int[] heights) {

        if (n == 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int oneStep = min_energy(n - 1, dp, heights)
                    + Math.abs(heights[n] - heights[n - 1]);

        int twoStep = Integer.MAX_VALUE;

        if (n > 1) {
            twoStep = min_energy(n - 2, dp, heights)
                    + Math.abs(heights[n] - heights[n - 2]);
        }

        return dp[n] = Math.min(oneStep, twoStep);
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


// TABULAR APPROACH 

class Solution {
    public int frogJump(int[] heights) {

        int n = heights.length;

        int[] dp = new int[n];

        dp[0] = 0;

        for (int i = 1; i < n; i++) {

            int oneStep = dp[i - 1]
                    + Math.abs(heights[i] - heights[i - 1]);

            int twoStep = Integer.MAX_VALUE;

            if (i > 1) {
                twoStep = dp[i - 2]
                        + Math.abs(heights[i] - heights[i - 2]);
            }

            dp[i] = Math.min(oneStep, twoStep);
        }

        return dp[n - 1];
    }
}
