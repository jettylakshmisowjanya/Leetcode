class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int r = n-k, s=0, pre = 0;
        for(int i = 0;i<cardPoints.length;i++){
            pre = pre + cardPoints[i];
            if(i==r-1){
                s = pre;
            }
        }
        int min = s,l=0;
        for(int i=r;i<n;i++){
            s = s - cardPoints[l++] + cardPoints[i];
            min = Math.min(min, s);
        }
        return pre - min;
    }
}