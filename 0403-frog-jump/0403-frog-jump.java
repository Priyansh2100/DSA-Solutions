class Solution {

    HashMap<Integer, Integer> map = new HashMap<>();
    int[][] dp;

    boolean solve(int curr_stone_idx, int prev_jump, int[] stones) {

        // Reached last stone
        if (curr_stone_idx == stones.length - 1) {
            return true;
        }

        // Memoization
        if (dp[curr_stone_idx][prev_jump] != -1) {
            return dp[curr_stone_idx][prev_jump] == 1;
        }

        boolean result = false;

        for (int nextjump = prev_jump - 1;
             nextjump <= prev_jump + 1;
             nextjump++) {

            if (nextjump <= 0) continue;

            int nextstone = stones[curr_stone_idx] + nextjump;

            if (map.containsKey(nextstone)) {

                result = result || solve(
                    map.get(nextstone),
                    nextjump,
                    stones
                );
            }
        }

        dp[curr_stone_idx][prev_jump] = result ? 1 : 0;

        return result;
    }

    public boolean canCross(int[] stones) {

        map.clear();

        int n = stones.length;

        for (int i = 0; i < n; i++) {
            map.put(stones[i], i);
        }

        dp = new int[n][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, 0, stones);
    }
}

// solve(0, 0)                    Stone = 0
// │
// └── Jump 1 → Stone 1
//     │
//     └── solve(1, 1)             Stone = 1
//         │
//         ├── Jump 1 → Stone 2 ❌ (not present)
//         │
//         └── Jump 2 → Stone 3
//             │
//             └── solve(2, 2)     Stone = 3
//                 │
//                 ├── Jump 1 → Stone 4 ❌
//                 │
//                 ├── Jump 2 → Stone 5
//                 │   │
//                 │   └── solve(3, 2)    Stone = 5
//                 │       │
//                 │       ├── Jump 1 → Stone 6
//                 │       │   │
//                 │       │   └── solve(4, 1)    Stone = 6
//                 │       │       │
//                 │       │       ├── Jump 1 → Stone 7 ❌
//                 │       │       │
//                 │       │       └── Jump 2 → Stone 8
//                 │       │           │
//                 │       │           └── solve(5, 2)   Stone = 8
//                 │       │               │
//                 │       │               ├── Jump 1 → Stone 9 ❌
//                 │       │               ├── Jump 2 → Stone 10 ❌
//                 │       │               └── Jump 3 → Stone 11 ❌
//                 │       │
//                 │       ├── Jump 2 → Stone 7 ❌
//                 │       │
//                 │       └── Jump 3 → Stone 8
//                 │           │
//                 │           └── solve(5, 3)    Stone = 8
//                 │               │
//                 │               ├── Jump 2 → Stone 10 ❌
//                 │               ├── Jump 3 → Stone 11 ❌
//                 │               │
//                 │               └── Jump 4 → Stone 12
//                 │                   │
//                 │                   └── solve(6, 4)    Stone = 12
//                 │                       │
//                 │                       ├── Jump 3 → Stone 15 ❌
//                 │                       ├── Jump 4 → Stone 16 ❌
//                 │                       │
//                 │                       └── Jump 5 → Stone 17 ✅
//                 │                           │
//                 │                           └── solve(7, 5)
//                 │                                   return true
//                 │
//                 └── Jump 3 → Stone 6
//                     │
//                     └── solve(4, 3)    Stone = 6
//                         │
//                         ├── Jump 2 → Stone 8
//                         │   │
//                         │   └── solve(5, 2)  [already visited state]
//                         │       └── false
//                         │
//                         ├── Jump 3 → Stone 9 ❌
//                         └── Jump 4 → Stone 10 ❌

// Final Result = true