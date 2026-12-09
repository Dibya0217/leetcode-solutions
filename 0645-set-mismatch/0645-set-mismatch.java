class Solution {
    public int[] findErrorNums(int[] nums) {
        int i = 0;
        int n = nums.length;
        int[] arr = new int[2];

        while(i < n) {
            int currIdx = nums[i] - 1;

            if(currIdx < n && currIdx != i && nums[currIdx] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[currIdx];
                nums[currIdx] = temp;
            } else i++;
        }

        for(int j = 0; j < n; j++) {
            if(nums[j] != j + 1) {
                arr[0] = nums[j];
                arr[1] = j + 1;
            }
        }
        return arr;
    }
}