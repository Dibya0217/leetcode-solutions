class Solution {
    public int findDuplicate(int[] nums) {
        int i = 0;
        int n = nums.length;

        while(i < n) {
            int curr = nums[i] - 1;
            if(i < n && curr != i && nums[curr] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[curr];
                nums[curr] = temp;
            } else i++;
        }

        for(int j = 0; j < n; j++) {
            if(nums[j]-1 != j) return nums[j];
        }
        return -1;
    }
}