class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        Arrays.sort(nums);
        dfs(out, new ArrayList<>(), nums, 0);
        return out;
    }

    public void dfs(List<List<Integer>> out, List<Integer> cur, int[] nums, int index){
        if(index == nums.length){
            out.add(new ArrayList<>(cur));
            return;
        }
        if(index > nums.length){
            return;
        }

        cur.add(nums[index]);
        dfs(out, cur, nums, index + 1);
        cur.remove(cur.size() - 1);

        while(index + 1 < nums.length && nums[index] == nums[index + 1]){
            index++;
        }
        dfs(out, cur, nums, index + 1);
    }
}
