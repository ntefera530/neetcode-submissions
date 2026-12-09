class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();
        setup(sMap, tMap);

        for(char c: s.toCharArray()){
            sMap.put(c, sMap.get(c) + 1);
        }

        for(char c: t.toCharArray()){
            tMap.put(c, tMap.get(c) + 1);
        }

        return sMap.equals(tMap);
    }

    public void setup(HashMap<Character, Integer> sMap, HashMap<Character, Integer> tMap){
        for(char c = 'a'; c <= 'z'; c++){
            sMap.put(c, 0);
            tMap.put(c, 0);
        }
    }
}
