class Solution {
    public int myAtoi(String s) {
        int i = 0, n = s.length();
        int ans = 0;
        boolean sign = false;

        // Skip leading spaces
        while(i < n && s.charAt(i) == ' '){
            i++;
        }

        // Handle sign
        if(i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')){
            sign = (s.charAt(i) == '-');
            i++;
        }
        while(i < n && Character.isDigit(s.charAt(i))){
            int digit = s.charAt(i) - '0';

            // Check overflow before multiplication
            if(ans > Integer.MAX_VALUE / 10 ||
               (ans == Integer.MAX_VALUE / 10 && digit > 7)){
                return !sign ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            ans = ans * 10 + digit;
            i++;
        }
        
        if(sign){
            ans = -ans;
        }
        return (int) ans;
    }
}