class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int i = 0, j = n-1;
        int[] num = new int[n];
        int count = n -1;

        while(i <= j) {
            if(nums[i] * nums[i] > nums[j] * nums[j]) {
                num[count] = nums[i] * nums[i];
                count--;
                i++;
            } else {
                num[count] = nums[j] * nums[j];
                count--;
                j--;
            }
        }
        return num;
    }
}