class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int s =0;
        for(int i =0;i<k;i++){
            s += cardPoints[i];
        }
        int max = s, n= cardPoints.length-1;
        int l = k-1;
        for(int r = n;r>n-k;r--){
            s = s - cardPoints[l--] + cardPoints[r];
            max = Math.max(max, s);
        }
        return max;
    }
}