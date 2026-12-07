class Solution {
    int[][] dp;

    public boolean checkPre(String prev,String current){
        int m = prev.length();
        int n = current.length();
        if(m>=n||n-m!=1){
            return false;
        }

        int i=0;
        int j=0;

        while(i<m && j<n){
            if(prev.charAt(i)==current.charAt(j)){
                i++;
            }

            j++;
        }

        return i==m;
    }

    public int helper(String[] words,int prev,int current){
        if(current>=words.length){
            return 0;
        }

        int take=0;
        int skip=0;

        if(dp[prev+1][current]!=-1){
            return dp[prev+1][current];
        }

        if(prev==-1|| checkPre(words[prev],words[current])){
            take = 1+helper(words,current,current+1);
        }

        skip=helper(words,prev,current+1);

        return dp[prev+1][current]=Math.max(take,skip);

    }

    public int longestStrChain(String[] words) {
        int n = words.length;
        dp=new int[n+1][n+1];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        return helper(words,-1,0);
    }
}