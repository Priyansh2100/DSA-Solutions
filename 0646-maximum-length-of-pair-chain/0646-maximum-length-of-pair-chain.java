class Solution {

    int[][] dp;

    public int solve(int i, int prev, int[][] pairs) {

        if(i == pairs.length) {
            return 0;
        }

        // prev + 1 because prev can be -1
        if(dp[i][prev + 1] != -1) {
            return dp[i][prev + 1];
        }

        // SKIP current pair
        int skip = solve(i + 1, prev, pairs);

        int take = 0;

        // TAKE current pair, only if compatible with previous pair
        if(prev == -1 || pairs[prev][1] < pairs[i][0]) {

            take = 1 + solve(i + 1, i, pairs);
        }

        return dp[i][prev + 1] = Math.max(skip, take);
    }

    public int findLongestChain(int[][] pairs) {

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int n = pairs.length;

        dp = new int[n][n + 1];

        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, -1, pairs);
    }
}