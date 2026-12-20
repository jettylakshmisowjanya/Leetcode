class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> hm = new HashMap<>();
        int n = nums.length;
        n = n/2;
        for(int i : nums){
            hm.put(i, hm.getOrDefault(i,0)+1);
        }
        for(int i : hm.keySet()){
            if(hm.get(i) > n){
                return i;
            }
        }
        return -1;
    }
}