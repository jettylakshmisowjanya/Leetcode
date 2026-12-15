class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> hs = new HashSet<>();
        char[] ch = s.toCharArray();
        int l=0, max=0;
        for(int r=0;r<ch.length;r++){
            while(hs.contains(ch[r])){
                hs.remove(ch[l++]);
            }
            hs.add(ch[r]);
            max = Math.max(max, r-l+1);
        }
        return max;
    }
}