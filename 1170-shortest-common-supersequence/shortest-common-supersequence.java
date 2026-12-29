class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length(); //i
        int m = str2.length(); //j

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                if (i == 0) {
                    dp[i][j] = j;
                } else if (j == 0) {
                    dp[i][j] = i;
                } else if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        System.out.print(dp[n][m]);

        String ans="";

        int i=n;
        int j=m;

        while(i>0 && j>0){
            if(str1.charAt(i-1)==str2.charAt(j-1)){
                ans+=str1.charAt(i-1);
                i--;
                j--;
            }
            else if(str1.charAt(i-1)!=str2.charAt(j-1)){
                if(dp[i-1][j]>=dp[i][j-1]){
                    ans+=str2.charAt(j-1);
                    j--;
                }
                else{
                    ans+=str1.charAt(i-1);
                    i--;
                }
            }
        }

        while(i>0){
            ans+=str1.charAt(i-1);
            i--;
        }

        while(j>0){
            ans+=str2.charAt(j-1);
            j--;
        }

        String rev="";
        int na = ans.length()-1;

        while(na>=0){
            rev+=ans.charAt(na--);
        }
        return rev;

    }
}