class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int max = 0,start =0;
        boolean[][] dp = new boolean[n][n];
        for(int i=n-1;i>=0;i--)
        {
            for(int j=0;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i<=1 || dp[i+1][j-1]){
                        dp[i][j] = true;
                        if(j-i+1 > max){
                            max = j-i+1;
                            start = i;
                        }
                    }
                }
            }
        }
        return s.substring(start, start+max);
    }
}