class Solution {
    int max = Integer.MIN_VALUE;
    int[] dp ;
    public int helper(int index,int[] nums){
        
        if(index>=nums.length){
            // max=Math.max(cnt,max);
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }

        int rob = nums[index]+helper(index+2,nums);
        int steal = helper(index+1,nums);

        return dp[index]=Math.max(rob,steal);
        // helper(index+2,cnt+nums[index],nums);
        // helper(index+1,cnt,nums);

    }
    public int rob(int[] nums) {
        dp= new int[nums.length+1];
        Arrays.fill(dp,-1);
        // helper(0,nums);

        return helper(0,nums);
    }
}