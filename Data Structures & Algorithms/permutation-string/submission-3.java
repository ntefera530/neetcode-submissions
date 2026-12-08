class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> s1Map = new HashMap<>();
        HashMap<Character, Integer> s2Map = new HashMap<>();

        setup(s1Map, s2Map);

        for(char c : s1.toCharArray()){
            s1Map.put(c, s1Map.get(c) + 1);
        }

        int l = 0;
        int r = 0;

        while(r < s2.length()){

            s2Map.put(s2.charAt(r), s2Map.get(s2.charAt(r)) + 1);

            if(r - l + 1 > s1.length()){
                s2Map.put(s2.charAt(l), s2Map.get(s2.charAt(l)) - 1);
                l++;
            }

            if(same(s1Map, s2Map)){
                return true;
            }
    
            r++;
        }

        return false;
    }

    public boolean same(HashMap<Character, Integer> one, HashMap<Character, Integer> two){
        return one.equals(two);
    }

    public void setup(HashMap<Character, Integer> one, HashMap<Character, Integer> two){
        for (char c = 'a'; c <= 'z'; c++) {
            //System.out.print(c + " ");
            one.put(c, 0);
            two.put(c, 0);
        }
    }
}
