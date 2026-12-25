class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);
        int s = intervals[0][0];
        int e = intervals[0][1];
        List<int[]> al = new ArrayList<>();
        for(int i=1;i<intervals.length;i++){
            if(s>intervals[i][1]){
                al.add(intervals[i]);
            }
            else if(e<intervals[i][0]){
                al.add(new int[]{s,e});
                s = intervals[i][0];
                e = intervals[i][1];
            }
            else{
                s = Math.min(s, intervals[i][0]);
                e = Math.max(e, intervals[i][1]);
            }
        }
        al.add(new int[]{s,e});
        int n = al.size();
        
        return al.toArray(new int[n][2]);
    }
}