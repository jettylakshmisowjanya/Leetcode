class Solution {
    public int findTheLongestBalancedSubstring(String s) {
        int i = 0,max = 0;
        while(i<s.length()){
            int z = 0;
            int o = 0;
            while(i<s.length() && s.charAt(i)=='0'){
                z++;
                i++;
            }

            while(i<s.length() && s.charAt(i)=='1'){
                o++;
                i++;
            }

            max = Math.max(max, Math.min(z,o)*2);
        }
        return max;
    }
}