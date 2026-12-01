class Solution {
    int[] dp;

    public int solve(int n){
        if(n<0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }

        if(n==0){
            return 1;
        }

        int n1= solve(n-1);
        int n2=solve(n-2);

        return dp[n]=n1+n2;
    }
    public int climbStairs(int n) {
        dp = new int [n+1];
        Arrays.fill(dp,-1);

        return solve(n);
    }
}