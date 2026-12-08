class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        int ans = 0; 
        int n = nums.length;
        long sum = 0;

        for (int num : nums) {
            sum += num;
        }

        long frontSum = 0;

        for (int i = 0; i < n; i++) {
            int firstDiv = i + 1;
            int secondDiv = n - i - 1;

            frontSum += nums[i];
            sum -= nums[i];

            long curr = 0;

            if (secondDiv == 0) {
                curr = frontSum / firstDiv;
            } else {
                curr = Math.abs(frontSum / firstDiv - sum / secondDiv);
            }

            if (curr < min) {
                min = curr;
                ans = i;
            }
        }

        return ans;
    }
}