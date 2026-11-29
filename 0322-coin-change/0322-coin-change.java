class Solution {

    static long[][] dp;

    public long coinCount(int i, int[] coins,int amount){

        if(i == coins.length){
            if(amount == 0) return 0;

            else return Integer.MAX_VALUE;  //NOT A VALID COMBINATIONS
        }

        if(dp[i][amount] != -1) {
            return dp[i][amount];
        }

        long skip = coinCount(i+1,coins,amount);
        if(amount-coins[i]<0) return dp[i][amount] = skip;

        long take = 1 + coinCount(i,coins,amount-coins[i]);

        return dp[i][amount] = Math.min(skip,take);

    }
    public int coinChange(int[] coins, int amount) {

        dp = new long[coins.length][amount + 1];

        for(int i = 0; i < coins.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        int ans = (int)coinCount(0,coins,amount);

        if(ans==Integer.MAX_VALUE) return -1;

        return ans;
        
    }
}

// coinCount(0, 11)
// │
// ├── SKIP coin 1
// │   │
// │   └── coinCount(1, 11)            ← coin 2
// │       │
// │       ├── SKIP coin 2
// │       │   │
// │       │   └── coinCount(2, 11)    ← coin 5
// │       │       │
// │       │       ├── SKIP coin 5
// │       │       │       └── coinCount(3, 11)
// │       │       │               └── INVALID → MAX_VALUE
// │       │       │
// │       │       └── TAKE coin 5
// │       │               └── coinCount(2, 6)
// │       │                       │
// │       │                       ├── SKIP coin 5
// │       │                       │       └── coinCount(3, 6)
// │       │                       │               └── INVALID → MAX_VALUE
// │       │                       │
// │       │                       └── TAKE coin 5
// │       │                               └── coinCount(2, 1)
// │       │                                       ├── SKIP coin 5
// │       │                                       │       └── coinCount(3,1)
// │       │                                       │               └── INVALID
// │       │                                       │
// │       │                                       └── TAKE ❌
// │       │                                               1 - 5 < 0
// │       │                                               └── return skip
// │       │
// │       └── TAKE coin 2
// │           │
// │           └── coinCount(1, 9)
// │                   │
// │                   ├── SKIP coin 2
// │                   │       └── coinCount(2, 9)
// │                   │               └── Try coin 5
// │                   │
// │                   └── TAKE coin 2
// │                           └── coinCount(1, 7)
// │                                   └── Continue taking coin 2
// │
// └── TAKE coin 1
//     │
//     └── 1 + coinCount(0, 10)
//             │
//             ├── SKIP coin 1
//             │   │
//             │   └── coinCount(1, 10)
//             │       │
//             │       ├── SKIP coin 2
//             │       │   │
//             │       │   └── coinCount(2, 10)
//             │       │       │
//             │       │       ├── SKIP coin 5
//             │       │       │       └── coinCount(3,10)
//             │       │       │               └── INVALID
//             │       │       │
//             │       │       └── TAKE coin 5
//             │       │               └── coinCount(2,5)
//             │       │                       │
//             │       │                       ├── SKIP coin 5
//             │       │                       │       └── INVALID
//             │       │                       │
//             │       │                       └── TAKE coin 5
//             │       │                               └── coinCount(2,0)
//             │       │                                       └── return 0
//             │       │
//             │       └── TAKE coin 2
//             │               └── coinCount(1,8)
//             │                       └── Continue
//             │
//             └── TAKE coin 1
//                     └── 1 + coinCount(0,9)
//                             └── Continue