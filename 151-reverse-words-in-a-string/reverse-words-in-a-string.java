class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] s1 = s.split("\\s+");
        int n = s1.length;
        StringBuilder sb = new StringBuilder();
        for(int i=n-1;i>=0;i--){
            sb.append(s1[i] + " ");
        }
        
        return sb.toString().trim();
    }
}