class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();

        dfs(out, new ArrayList<>(), nums, 0, seen);
        return out;
    }

    public void dfs(List<List<Integer>> out, List<Integer> cur, int[] nums, int size, Set<Integer> seen){
        if(cur.size() == nums.length){
            out.add(new ArrayList<>(cur));
            return;
        }
        if(cur.size() > nums.length){
            return;
        }

        for(int i = 0; i < nums.length; i++){

            if(!seen.contains(nums[i])){
                cur.add(nums[i]);
                seen.add(nums[i]);

                dfs(out, cur, nums, size + 1, seen);

                seen.remove(nums[i]);
                cur.remove(cur.size() - 1);
            }
        }
    }
}
