class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(candidates);
        sum(ans, temp, target, 0, candidates);
        return ans;
    }

    void sum(List<List<Integer>> ans, List<Integer> temp, int rem, int start, int[] candidates) {
        if(rem < 0) return;
        if(rem == 0) ans.add(new ArrayList(temp));

        for(int i = start; i < candidates.length; i++) {
            if(i > start && candidates[i] == candidates[i-1]) continue;
            temp.add(candidates[i]);
            sum(ans, temp, rem-candidates[i], i+1, candidates);
            temp.remove(temp.size()-1);
        }
    }
}