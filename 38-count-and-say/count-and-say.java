class Solution {
    public String countAndSay(int n) {
        StringBuilder sb = new StringBuilder("1");
        
        for(int i = 1;i<n;i++){
            StringBuilder sb1 = new StringBuilder();
            int l = 0;
            for(int j=0;j<sb.length();j++){
                if(sb.charAt(l)!=sb.charAt(j)){
                    sb1.append(j-l);
                    sb1.append(sb.charAt(l));
                    
                    l = j;
                }
            }

            sb1.append(sb.length() - l);
            sb1.append(sb.charAt(l));

            sb = sb1;
        }
        return sb.toString();
    }
}