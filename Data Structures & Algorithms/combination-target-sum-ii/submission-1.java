class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> out = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(out, new ArrayList<>(), candidates, 0, 0, target);
        return out;
    }

    public void dfs(List<List<Integer>> out, List<Integer> cur, int[] candidates, int sum, int index, int target){
        if(sum == target){
            out.add(new ArrayList<>(cur));
            return;
        }
        if(sum > target || index >= candidates.length){
            return;
        }

        cur.add(candidates[index]);
        dfs(out, cur, candidates, sum + candidates[index], index + 1, target);
        cur.remove(cur.size() - 1);
        while(index < candidates.length - 1 && candidates[index] == candidates[index + 1]){
            index++;
        }        
        dfs(out, cur, candidates, sum, index + 1, target);
    }
    
}
