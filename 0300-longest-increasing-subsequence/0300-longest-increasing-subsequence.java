class Solution {

    static int [][]dp;

    public int solve(int[] nums,int prev_idx,int idx){

        if(idx>=nums.length){
            return 0;
        }

        if (prev_idx != -1 && dp[prev_idx][idx] != -1)
            return dp[prev_idx][idx];

        int take = 0;
        if(prev_idx == -1 || nums[prev_idx]<nums[idx]){
    
         take = 1 + solve(nums,idx,idx+1);
        }

        int skip = solve(nums,prev_idx,idx+1);
        
         if (prev_idx != -1)
            dp[prev_idx][idx] = Math.max(take, skip);

        return Math.max(take, skip);
    }
    public int lengthOfLIS(int[] nums) {
        dp = new int[2501][2501];

        for(int[] row : dp){
            Arrays.fill(row, -1);
        }

        return solve(nums,-1,0);
    }
}