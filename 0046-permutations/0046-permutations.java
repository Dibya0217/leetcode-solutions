class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        permutations(ans, temp, nums);
        return ans;
    }

    void permutations(List<List<Integer>> ans, List<Integer> temp, int[] nums) {
        if(nums.length == temp.size()) ans.add(new ArrayList(temp));

        for(int i = 0; i < nums.length; i++) {
            if(temp.contains(nums[i])) continue;
            temp.add(nums[i]);
            permutations(ans, temp, nums);
            temp.remove(temp.size() - 1);
        }
    }
}