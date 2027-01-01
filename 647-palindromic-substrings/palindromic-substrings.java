class Solution {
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

        int count = 0;

        for (int j = i; j < s.length(); j++) {
            curr += s.charAt(j);

            if (isPalindrome(curr))
                count++;
        }

        return count + helper(i + 1, "", s);
    }

    public int countSubstrings(String s) {
        if (s.length() == 1)
            return 1;

        return helper(0, "", s);
    }
}