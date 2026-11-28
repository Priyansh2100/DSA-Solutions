class Solution {

    static int []dp;
    public int mincost(int[] cost, int n){
        if(n == 0 || n ==1) return cost[n];

        if(dp[n]!=-1) return dp[n];

        dp[n] = cost[n] + Math.min(mincost(cost,n-1),mincost(cost,n-2));

        return cost[n] + Math.min(mincost(cost,n-1),mincost(cost,n-2));
    }
    public int minCostClimbingStairs(int[] cost) {
        
        int n = cost.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        return  Math.min(mincost(cost,n-1),mincost(cost,n-2));
    }
}

// minCostClimbingStairs(cost)
// │
// ├── mincost(2)                    ← n-1
// │   │
// │   ├── mincost(1)                 ← DP calculate karne ke liye
// │   │       └── return 15
// │   │
// │   ├── mincost(0)                 ← DP calculate karne ke liye
// │   │       └── return 10
// │   │
// │   │   dp[2] = 20 + min(15,10)
// │   │          = 20 + 10
// │   │          = 30
// │   │
// │   ├── mincost(1)                 ← Return statement ke liye DOBARA
// │   │       └── return 15
// │   │
// │   ├── mincost(0)                 ← Return statement ke liye DOBARA
// │   │       └── return 10
// │   │
// │   └── return 20 + min(15,10)
// │             = 30
// │
// └── mincost(1)                     ← n-2 (main function se)
//         └── return 15

// Final:
// min(30,15) = 15