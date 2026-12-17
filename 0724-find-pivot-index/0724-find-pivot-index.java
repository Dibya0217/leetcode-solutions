class Solution {
    public int pivotIndex(int[] nums) {
        // sum 
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        // find pivot
        int sub = 0;

        for(int i = 0; i < nums.length; i++) {
            sum -= nums[i];
            if(sum == sub) return i;
            else sub += nums[i];
        }
        return -1;
    }
}