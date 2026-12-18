class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> hs1 = new HashSet<>();
        Set<Integer> hs2 = new HashSet<>();
        List<List<Integer>> al = new ArrayList<>();

        for(int i : nums1){
            hs1.add(i);
        }
        
        for(int i : nums2){
            hs2.add(i);
        }

        for(int i : nums2){
            if(hs1.contains(i)){
                hs1.remove(i);
                hs2.remove(i);
            }
        }
        
        al.add(new ArrayList<>(hs1));
        al.add(new ArrayList<>(hs2));
        return al;
    }
}