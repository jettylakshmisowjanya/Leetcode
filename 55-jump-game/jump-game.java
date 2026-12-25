class Solution {
    public boolean canJump(int[] nums) {
        int max = 0,i=0,n=0;
        while(i<=max){
            // n = i + nums[i];

            max = Math.max(max, i+nums[i]);
            if(max>=nums.length-1){
                return true;
            }
            i++;
        }
        return false;
    }
}