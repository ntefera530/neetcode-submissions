class Solution {
    public List<String> generateParenthesis(int n) {
        //opens allowed are 3
        List<String> out = new ArrayList<>();
        dfs(out, n, 0, 0, "");
        return out;
    }

    public void dfs(List<String> out, int n, int open, int close, String str){
        if(open == close && open == n){
            out.add(str);
        }

        if(close > open){
            return;
        }

        if(open < n){
            dfs(out, n, open + 1, close, str + "(");
        }
        
        if(close < open){
            dfs(out, n, open, close + 1, str + ")");
        }
        
    }
}
