class Solution {
    public int findMin(int[] nums) {
        if(nums.length == 1) return nums[0];
        int low = 0, high = nums.length-1;

        while(low < high) {
            // if(nums[low] < nums[high]) return nums[low];

            int mid = (low + high)/2;
            if(nums[high] < nums[mid]) low = mid + 1;
            else high = mid;
        }
        return nums[low];
    }
}