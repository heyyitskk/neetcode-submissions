class Solution {
    private int helper(int index, int[] dp){
        if(index <= 1) return 1;
        if(dp[index] != -1) return dp[index];
        int left = helper(index - 1, dp);
        int right = helper(index - 2, dp);
        return dp[index] = left + right;
    }
    public int climbStairs(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return helper(n, dp);
    }
}
