class Solution {
    public int maxDepth(String s) {
        int max=0;
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c=='('){
                st.push('(');
                max = Math.max(max, st.size());
            }
            else if(c==')'){
                st.pop();
            }
        }
        return max;
    }
}