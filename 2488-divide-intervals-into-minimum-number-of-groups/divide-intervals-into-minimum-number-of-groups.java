class Solution {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        int[] left = new int[n];
        int[] right = new int[n];
        for(int i=0;i<n;i++){
            left[i] = intervals[i][0];
            right[i] = intervals[i][1];
        }
        Arrays.sort(left);
        Arrays.sort(right);
        int max=0,c=0;
        int i=0,j=0;
        while(i<n && j<n){
            if(left[i] <= right[j]){
                c++;
                i++;
            }
            else{
                c--;
                j++;
            }
            max = Math.max(max,c);
        }
        return max;
    }
}