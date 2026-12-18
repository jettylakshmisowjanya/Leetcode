class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> hs1 = new HashSet<>();
        Set<Integer> hs2 = new HashSet<>();
        List<List<Integer>> al = new ArrayList<>();
        List<Integer> a1 = new ArrayList<>();
        List<Integer> a2 = new ArrayList<>();

        for(int i : nums1){
            hs1.add(i);
        }
        
        for(int i : nums2){
            hs2.add(i);
        }

        for(int i : hs1){
            if(!hs2.contains(i)){
                a1.add(i);
            }
        }
        for(int i : hs2){
            if(!hs1.contains(i)){
                a2.add(i);
            }
        }
        al.add(a1);
        al.add(a2);
        return al;
    }
}