class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length()-1;
        int j = num2.length()-1;
        StringBuilder sb = new StringBuilder();
        int c = 0;
        while(i>=0 && j>=0){
            int n1 = num1.charAt(i) - '0';
            int n2 = num2.charAt(j) - '0';

            int s = n1 + n2 + c;
            sb.append(s%10);
            c = s/10;
            i--;
            j--;
        }
        while(i>=0){
            int n1 = num1.charAt(i) - '0';

            int s = n1 + c;
            sb.append(s%10);
            c = s/10;
            i--;
        }

        while(j>=0){
            int n2 = num2.charAt(j) - '0';

            int s = n2 + c;
            sb.append(s%10);
            c = s/10;
            j--;
        }
        if(c>0){
            sb.append(c);
        }
        return sb.reverse().toString();
    }
}