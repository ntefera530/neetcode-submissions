class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> out = new ArrayList<>();
        dfs(out, new ArrayList<>(), nums, target, 0);
        return out;
    }

    public void dfs(List<List<Integer>> out, List<Integer> cur, int[] nums,int target, int index){
        if(index >= nums.length){
            return;
        }

        if(target == 0){
            out.add(new ArrayList<>(cur));
            return;
        }
        if(target < 0){
            return;
        }

        cur.add(nums[index]);
        dfs(out, cur, nums, target - nums[index], index);
        cur.remove(cur.size() - 1);
        dfs(out, cur, nums, target , index + 1);
    }
}
