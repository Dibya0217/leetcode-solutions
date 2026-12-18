class Solution {
    public boolean search(int[] nums, int target) {
        int low = 0, high = nums.length-1;

        while(low <= high) {
            int mid = (low + high)/2;
            if(nums[mid] == target) return true;
            
            if(nums[mid] == nums[low] && nums[mid] == nums[high]) {
                low++;
                high--;
            }

            // check if left side is sorted or not 
            else if(nums[mid] >= nums[low]) {
                if(nums[low] <= target && nums[mid] > target) high = mid - 1;
                else low = mid + 1;
            }
            // check if right side is sorted or not
            else {
                if(nums[high] >= target && nums[mid] < target) low = mid + 1;
                else high = mid - 1; 
            }
        }
        return false;
    }
}