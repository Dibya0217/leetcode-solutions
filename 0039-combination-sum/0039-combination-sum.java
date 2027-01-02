class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        sum(ans, temp, target, 0, candidates);
        return ans;
    }

    void sum(List<List<Integer>> ans, List<Integer> temp, int rem, int start, int[] candidates) {
        if(rem < 0) return;
        if(rem == 0) ans.add(new ArrayList(temp));

        for(int i = start; i < candidates.length; i++) {
            temp.add(candidates[i]);
            sum(ans, temp, rem-candidates[i], i, candidates);
            temp.remove(temp.size()-1);
        }
    }
}