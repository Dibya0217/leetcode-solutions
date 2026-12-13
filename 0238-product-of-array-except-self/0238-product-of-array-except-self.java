class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prev = 1, after = 1;
        int n = nums.length;
        int[] prevArr = new int[n];
        int[] afterArr = new int[n];

        //prev
        for(int i = 0;i < n; i++) {
            prevArr[i] = prev;
            prev *= nums[i];
        }

        //after
        for(int i = n-1;i >= 0; i--) {
            afterArr[i] = after;
            after *= nums[i];
        }

        //curr
        for(int i = 0;i < n; i++) {
            nums[i] = prevArr[i] * afterArr[i];
        }
        return nums;
    }
}