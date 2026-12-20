class Solution {
    public int numberOfSubstrings(String s) {
        int[] fq = new int[3];
        int sum = 0,l=0;
        
        for(int r=0;r<s.length();r++)
        {
            char c = s.charAt(r);
            fq[c-'a']++;
            while(fq[0]>0 && fq[1]>0 && fq[2]>0){
                sum += s.length()-r;
                fq[s.charAt(l)-'a']--;
                l++;
            }
        }
        return sum;
    }
}