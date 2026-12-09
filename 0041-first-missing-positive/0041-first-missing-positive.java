class Solution {
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        int num = 1;
        int n = nums.length;

        while(i < n) {
            int curr = nums[i] - 1;
            if(i < n && nums[i] > 0 && nums[i] < n && curr != i && nums[curr] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[curr];
                nums[curr] = temp;
            } else i++;
        }

        for(int j = 0; j < n; j++) {
            if(nums[j]-1 != j) return j+1;
        }
        return n+1;
    }
}