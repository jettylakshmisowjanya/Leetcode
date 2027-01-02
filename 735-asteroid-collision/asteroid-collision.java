class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        boolean f = false;
        int n = asteroids.length;
        for(int i=n-1;i>=0;i--){
            f = false;
            while(!st.isEmpty() && st.peek()<0 && asteroids[i]>0){
                if(-st.peek() <= asteroids[i]){
                    if(-st.peek() == asteroids[i]){
                        st.pop();
                        f = true;
                        break;
                    }
                    else{
                        st.pop();
                    } 
                } 
                else{
                    f = true;
                    break;
                }
            }
            if(!f){
                st.push(asteroids[i]);
            }
        }
        int[] arr = new int[st.size()];
        for(int i=0;i<arr.length;i++){
            arr[i] = st.pop();
        }
        return arr;
    }
}