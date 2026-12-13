class Solution {
    public char shift(char ch, int num) {
        return (char) ('a' + (ch - 'a' + num) % 26);
    }

    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();
        char[] og = s.toCharArray();
        char[] ans = new char[n];

        int total = 0;

        for (int i = n - 1; i >= 0; i--) {
            total = (total + shifts[i]) % 26;

            ans[i] = shift(og[i], total);
        }

        String sAns = "";

        for (char ch : ans) {
            sAns += ch;
        }

        return sAns;
    }
}