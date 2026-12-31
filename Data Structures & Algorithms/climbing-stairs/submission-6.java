class Solution {
    int[] memo;
    public int climbStairs(int n) {
        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        return dfs(n);
    }

    public int dfs(int n){

        if(memo[n] != -1){
            return memo[n];
        }

        if(n == 0){
            return 1;
        }
        if(n == 1){
            return 1;
        }

        memo[n] = dfs(n - 1) + dfs(n - 2);

        return memo[n];
    }
}
