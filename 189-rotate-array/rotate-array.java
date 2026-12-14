class Solution {

    public void func(int[] nums, int l, int h){
        while(l<h){
            int t = nums[l];
            nums[l] = nums[h];
            nums[h] = t;
            h--;
            l++;
        }
    }

    
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        func(nums, 0, n-k-1);
        func(nums, n-k, n-1);
        func(nums, 0, n-1);
    }
}