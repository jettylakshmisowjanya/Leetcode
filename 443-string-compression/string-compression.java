class Solution {
    public int compress(char[] chars) {
        StringBuilder sb = new StringBuilder();
        int l = 0;
        for(int r=1;r<chars.length;r++){
            if(chars[l]!=chars[r]){
                int c = r-l;
                sb.append(chars[l]);
                if(c!=1){
                    sb.append(c);
                }
                l = r;
            }
        }
        int c = chars.length-l;
        sb.append(chars[l]);
        if(c!=1){
            sb.append(c);
        }
        for(int i=0;i<sb.length();i++){
            chars[i] = sb.charAt(i);
        }
        return sb.length();
    }
}