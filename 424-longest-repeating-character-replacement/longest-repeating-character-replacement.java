class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int l = 0,max=0, mf = 0;
        for(int r = 0;r<s.length();r++){
            char c = s.charAt(r);
            int fq = ++freq[c-'A'];
            mf = Math.max(mf, fq);
            while(r-l+1-mf > k && l<r){
                char d = s.charAt(l++);
                fq = --freq[d-'A'];
                mf = 0;
                for(int i = 0;i<26;i++){
                    mf = Math.max(mf, freq[i]);
                }
            }
            max = Math.max(max, r-l+1);
        }
        return max;
    }
}