class Solution {
    int[] dp;

    public boolean isPalindrome(String s) {
        int n = s.length();

        if (n == 1)
            return true;

        int i = n - 1;

        while (i >= n / 2) {
            if (s.charAt(n - 1 - i) != s.charAt(i))
                return false;
            i--;
        }

        return true;
    }

    public int helper(int i, String curr, String s) {
        if (i >= s.length())
            return 0;

        if (dp[i] != -1)
            return dp[i];

        int count = 0;

        for (int j = i; j < s.length(); j++) {
            curr += s.charAt(j);

            if (isPalindrome(curr))
                count++;
        }

        return dp[i] = count + helper(i + 1, "", s);
    }

    public int countSubstrings(String s) {
        int n = s.length();

        dp = new int[n];
        Arrays.fill(dp, -1);

        return helper(0, "", s);
    }
}