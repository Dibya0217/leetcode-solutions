class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0, n = nums.length;
        while(i < n) {
            int currIdx = nums[i] - 1;

            if(currIdx < n && currIdx != i && nums[currIdx] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[currIdx];
                nums[currIdx] = temp;
            } else i++;
        }

        List<Integer> list = new ArrayList<>();

        for(int j = 0; j < n; j++) {
            if(nums[j] != j + 1) list.add(j + 1);
        }

        return list;
    }
}