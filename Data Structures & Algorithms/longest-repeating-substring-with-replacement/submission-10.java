class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;

        HashMap<Character, Integer> countMap = new HashMap<>();
        int max = 0;
        
        while(r < s.length()){
            countMap.put(s.charAt(r), countMap.getOrDefault(s.charAt(r), 0) + 1);
            while((r - l + 1) - getMax(countMap) > k){
                countMap.put(s.charAt(l), countMap.get(s.charAt(l)) - 1);
                l++;
            }
            
            max = Math.max(r - l + 1, max); 
            
            r++;
        }

        return max;
    }

    public int getMax(HashMap<Character, Integer> map){
        int max = -1;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            max = Math.max(max, entry.getValue());
        }

        return max;
    }
}
