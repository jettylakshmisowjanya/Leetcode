class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> hm = new HashMap<>();
        hm.put(0,1);
        int s = 0,pre=0;
        for(int i : nums){
            pre += i;
            if(hm.containsKey(pre-goal)){
                s += hm.get(pre-goal);
            }
            hm.put(pre, hm.getOrDefault(pre, 0)+1);
        }
        return s;
    }
}