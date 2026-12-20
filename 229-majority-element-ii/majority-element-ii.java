class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> al = new ArrayList<>();
        int n = nums.length/3;
        Map<Integer,Integer> hm = new  HashMap<>();
        for(int i : nums){
            hm.put(i, hm.getOrDefault(i,0)+1);
        }
        for(int i : hm.keySet()){
            if(hm.get(i)>n){
                al.add(i);
            }
        }
        return al;
    }
}