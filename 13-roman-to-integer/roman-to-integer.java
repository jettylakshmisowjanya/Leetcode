class Solution {
    public int romanToInt(String s) {
        Map<Character,Integer> hm = new HashMap<>();
        int ans = 0;
        hm.put('I',1);
        hm.put('V',5);
        hm.put('X',10);
        hm.put('L',50);
        hm.put('C',100);
        hm.put('D',500);
        hm.put('M',1000);
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(i+1<s.length() && hm.get(c)<hm.get(s.charAt(i+1))){
                ans -= hm.get(c);
            }
            else{
                ans += hm.get(c);
            }
        }
        return ans;
    }
}