class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> hs = new HashSet<>();
        int c, j, max = 0;
        for(int i : nums){
            hs.add(i);
        }

        for(int i : hs){
            if(!hs.contains(i-1)){
                c = 1;
                j=i;

                while(hs.contains(++j)){
                    c++;
                }
                max = Math.max(max, c);
            }
            
        }
        return max;
    }
}