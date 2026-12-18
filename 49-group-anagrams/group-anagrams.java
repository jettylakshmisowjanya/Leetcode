class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hm = new HashMap<>();
        List<List<String>> al = new ArrayList<>();
        for(String s : strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String str = new String(c);
            hm.putIfAbsent(str, new ArrayList());
            hm.get(str).add(s);
        }

        for(List<String> i : hm.values()){
            al.add(i);
        }
        return al;
    }
}