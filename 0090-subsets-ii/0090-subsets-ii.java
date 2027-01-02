class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Arrays.sort(nums);
        sets(ans, path, 0, nums);
        return ans;
    }
    void sets(List<List<Integer>> ans, List<Integer> path, int start, int[] nums) {
        ans.add(new ArrayList(path));

        for(int i = start; i < nums.length; i++) {
            if(i > start && nums[i] == nums[i-1]) continue;
            path.add(nums[i]);
            sets(ans, path, i + 1, nums);
            path.remove(path.size()-1);
        }
    }
}