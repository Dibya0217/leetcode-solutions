class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int i = 0, n = nums.length;
        while(i < n) {
            int curr = nums[i] - 1;
            if(i < n && curr != i && nums[curr] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[curr];
                nums[curr] = temp;
            } else i++;
        }

        List<Integer> list = new ArrayList<>();

        for(int j = 0; j < n; j++) {
            if(nums[j] -1 != j) list.add(nums[j]);
        }
        return list;
    }
}