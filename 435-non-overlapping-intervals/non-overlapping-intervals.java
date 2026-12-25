class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);
        int e = intervals[0][1],c=0;
        for(int i=1;i<intervals.length;i++){
            if(e>intervals[i][0]){
                e = Math.min(e, intervals[i][1]);
                c++;
            }
            else{
                e = intervals[i][1];
            }
        }
        return c;
    }
}