class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int s = newInterval[0];
        int e = newInterval[1];
        List<int[]> al = new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            if(s>intervals[i][1]){
                al.add(intervals[i]);
            }
            else if(e<intervals[i][0]){
                al.add(new int[]{s,e});
                for(int j=i;j<intervals.length;j++){
                    al.add(intervals[j]);
                }
                return al.toArray(new int[al.size()][2]);
            }
            else{
                s = Math.min(s, intervals[i][0]);
                e = Math.max(e, intervals[i][1]);
            }
        }
        al.add(new int[]{s,e});
        return al.toArray(new int[al.size()][2]);
    }
}