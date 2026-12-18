class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> al = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int i : candies){
            max = Math.max(max, i);
        }
        for(int i : candies){
            if(i+extraCandies >= max){
                al.add(true);
            }
            else{
                al.add(false);
            }
        }
        return al;
    }
}