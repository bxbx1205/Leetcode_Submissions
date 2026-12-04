class Solution {
    int[] dp;

    public int helper(int start, int end, int[] nums) {
        if (start > end) {
            return 0;
        }

        if (dp[start] != -1) {
            return dp[start];
        }

        int steal = nums[start] + helper(start + 2, end, nums);
        int notSteal = helper(start + 1, end, nums);

        return dp[start] = Math.max(steal, notSteal);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1){
            return nums[0];
        }
        dp = new int[n];
        Arrays.fill(dp, -1);

        int secondHalf = helper(1, n - 1, nums);
        Arrays.fill(dp, -1);

        int firstHalf = helper(0, n - 2, nums);

        return Math.max(firstHalf, secondHalf);
    }
}