class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();

        dfs(out, new ArrayList<>(), nums, 0);
        return out;
    }

    public void dfs(List<List<Integer>> out, List<Integer> cur, int[] nums, int index){
        if(index >= nums.length){
            out.add(new ArrayList<>(cur));
            return;
        }

        cur.add(nums[index]);
        dfs(out, cur, nums, index + 1);
        cur.remove(cur.size() - 1);
        dfs(out, cur, nums, index + 1);
    }
}
