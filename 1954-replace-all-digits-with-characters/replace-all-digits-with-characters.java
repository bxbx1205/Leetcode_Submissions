class Solution {

    public void shift(char[] nums, char ch, int num, int i) {
        nums[i] = (char)(ch + num);
    }

    public String replaceDigits(String s) {
        int n = s.length();
        char[] nums = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                continue;
            }

            char ch = s.charAt(i - 1);
            int num = s.charAt(i) - '0';

            shift(nums, ch, num, i);
        }

        String ans = "";

        for (char ch : nums) {
            ans += ch;
        }

        return ans;
    }
}