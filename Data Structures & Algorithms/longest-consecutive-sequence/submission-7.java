class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int x : nums){
            seen.add(x);
        }

        int max = 0;

        for(int x : nums){
            if(seen.contains(x + 1)){
                continue;
            }

            int count = 0;
            int num = x;
            while(seen.contains(num)){
                count++;
                num--;   
            }

            max = Math.max(count, max);
        }   

        return max;     
    }
}
