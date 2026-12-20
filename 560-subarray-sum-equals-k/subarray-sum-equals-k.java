class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> hm = new HashMap<>();
        hm.put(0,1);
        int s = 0,pre=0;
        for(int i=0;i<nums.length;i++){
            pre += nums[i];
            if(hm.containsKey(pre-k)){
                s += hm.get(pre-k);
            }
            hm.put(pre, hm.getOrDefault(pre, 0)+1);
        }
        return s;
    }
}