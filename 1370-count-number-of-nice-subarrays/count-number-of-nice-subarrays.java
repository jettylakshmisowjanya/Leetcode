class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k-1);
    }

    public int atMost(int[] nums, int k){
        int c = 0, s = 0;
        int l = 0;
        for(int i = 0;i < nums.length;i++){
            if(nums[i]%2!=0){
                c++;
            }
            while(c>k){
                if(nums[l]%2!=0){
                    c--;
                }
                l++;
            }
            s += i-l+1;
        }
        return s;
    }
}