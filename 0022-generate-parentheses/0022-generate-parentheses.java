class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generate(ans, n, 0, 0, "");
        return ans;
    }
    void generate(List<String> ans, int n, int open, int close, String s) {
        if(open == n && close == n) {
            ans.add(s);
            return;
        }
        if(open < n) generate(ans, n, open+1, close, s + "(");
        if(close < open) generate(ans, n, open, close+1, s + ")");
    }
}