class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int c = atMost(nums, k) - atMost(nums, k-1);
        return c;
    }

    public int atMost(int[] nums, int k){
        int c = 0,l=0;
        Map<Integer,Integer> hm = new HashMap<>();
        for(int r=0;r<nums.length;r++){
            hm.put(nums[r],hm.getOrDefault(nums[r],0)+1);
            while(hm.size()>k){
                if(hm.get(nums[l])==1){
                    hm.remove(nums[l]);
                }
                else{
                    hm.put(nums[l],hm.get(nums[l])-1);
                }
                l++;
            }
            c = c + r - l + 1;
        }
        return c;
    }
}