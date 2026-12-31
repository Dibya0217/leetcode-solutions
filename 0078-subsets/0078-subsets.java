class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        sets(nums, 0, new ArrayList<>(), res);
        return res;
    }

    void sets(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));

        for(int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            sets(nums, i + 1, path, res);
            path.remove(path.size()-1);
        }
    }
}