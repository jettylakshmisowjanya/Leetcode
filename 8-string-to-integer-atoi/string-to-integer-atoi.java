class Solution {
    public int myAtoi(String s) {
        boolean neg = false;
        boolean flag = false;
        long ans = 0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                ans = ans*10 + c - '0';
                flag = true;

                if(!neg && ans > Integer.MAX_VALUE){
                    return Integer.MAX_VALUE;
                }

                if(neg && -ans < Integer.MIN_VALUE){
                    return Integer.MIN_VALUE;
                }
            }
            else if((c=='-' || c=='+') && !flag)
            {
                neg = (c=='-');
                flag = true;
            }
            else if(c == ' ' && !flag){
                continue;
            }
            else{
                break;
            }
        }
        
        if(neg){
            ans = -ans;
        }
        return (int) ans;
    }
}