class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String str : strs){

            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }

        List<List<String>> out = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            out.add(entry.getValue());
        }

        return out;
    }
}
